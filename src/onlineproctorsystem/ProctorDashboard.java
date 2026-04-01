/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
// ProctorDashboard.java
package onlineproctorsystem;

import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.util.Objects;

public class ProctorDashboard extends JFrame {
    private JTextArea resultArea;

    public ProctorDashboard() {
        setTitle("Proctor Dashboard");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Result Panel
        JPanel resultPanel = new JPanel(new BorderLayout());
        resultPanel.setBorder(BorderFactory.createTitledBorder("Student Results"));

        resultArea = new JTextArea();
        resultArea.setFont(new Font("Monospaced", Font.PLAIN, 16));
        resultArea.setEditable(false);
        JScrollPane resultScroll = new JScrollPane(resultArea);
        resultPanel.add(resultScroll, BorderLayout.CENTER);

        loadResults();

        // Snapshot Panel
        JPanel snapshotPanel = new JPanel();
        snapshotPanel.setLayout(new FlowLayout());
        snapshotPanel.setBackground(Color.WHITE);
        snapshotPanel.setBorder(BorderFactory.createTitledBorder("Webcam Snapshots"));

        loadSnapshots(snapshotPanel);

        // Split pane to hold results and snapshots
        JSplitPane splitPane = new JSplitPane(JSplitPane.VERTICAL_SPLIT, resultPanel, new JScrollPane(snapshotPanel));
        splitPane.setDividerLocation(300);
        add(splitPane, BorderLayout.CENTER);

        // Panel to remove student result
        JPanel removePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        removePanel.setBorder(BorderFactory.createTitledBorder("Remove Student Result"));

        JLabel label = new JLabel("Student Username: ");
        JTextField studentField = new JTextField(15);
        JButton removeBtn = new JButton("Remove Result");

        removePanel.add(label);
        removePanel.add(studentField);
        removePanel.add(removeBtn);

        add(removePanel, BorderLayout.SOUTH);

        // Action for remove button
        removeBtn.addActionListener(e -> {
            String studentName = studentField.getText().trim();
            if (studentName.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter a student username.", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            int confirm = JOptionPane.showConfirmDialog(this,
                    "Are you sure you want to remove result for \"" + studentName + "\"?",
                    "Confirm Remove", JOptionPane.YES_NO_OPTION);

            if (confirm == JOptionPane.YES_OPTION) {
                ResultManager.removeStudentResult(studentName);
                loadResults(); // refresh results display
                JOptionPane.showMessageDialog(this, "Result removed successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
                studentField.setText("");
            }
        });

        setVisible(true);
    }

    private void loadResults() {
        StringBuilder log = new StringBuilder("Student Results (✅ Legit / ❌ Cheated)\n\n");
        try (BufferedReader reader = new BufferedReader(new FileReader("results.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 3) {
                    String name = parts[0];
                    String score = parts[1];
                    String status = parts[2];
                    String emoji = status.equals("Legit") ? "✅" : "❌";
                    log.append(name).append(" - Score: ").append(score).append(" ").append(emoji)
                       .append(" (Status: ").append(status).append(")\n");
                }
            }
        } catch (IOException e) {
            log.append("Error reading results.txt\n");
            e.printStackTrace();
        }
        resultArea.setText(log.toString());
    }

    private void loadSnapshots(JPanel panel) {
        File folder = new File("snapshots");
        if (!folder.exists()) {
            folder.mkdirs();
        }

        File[] files = folder.listFiles((dir, name) -> name.toLowerCase().endsWith(".jpg"));
        if (files != null && files.length > 0) {
            for (File file : Objects.requireNonNull(files)) {
                try {
                    ImageIcon icon = new ImageIcon(file.getAbsolutePath());
                    Image scaledImg = icon.getImage().getScaledInstance(160, 120, Image.SCALE_SMOOTH);
                    JLabel label = new JLabel(new ImageIcon(scaledImg));
                    label.setText(file.getName());
                    label.setHorizontalTextPosition(JLabel.CENTER);
                    label.setVerticalTextPosition(JLabel.BOTTOM);
                    label.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
                    panel.add(label);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        } else {
            JLabel noImage = new JLabel("No snapshots found.");
            panel.add(noImage);
        }
    }
}


