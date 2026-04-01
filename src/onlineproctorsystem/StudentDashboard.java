/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package onlineproctorsystem;

import javax.swing.*;
import java.awt.*;

public class StudentDashboard extends JFrame {
    public StudentDashboard(String studentName) {
        setTitle("Student Dashboard");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JButton startExamBtn = new JButton("Start Exam");
        startExamBtn.setFont(new Font("Arial", Font.BOLD, 18));
        startExamBtn.setBackground(new Color(100, 180, 100));
        startExamBtn.setForeground(Color.WHITE);
        startExamBtn.addActionListener(e -> {
            dispose();
            new ExamFrame(studentName);
        });

        JPanel panel = new JPanel();
        panel.setBackground(new Color(240, 255, 240));
        panel.setBorder(BorderFactory.createEmptyBorder(200, 200, 200, 200));
        panel.add(startExamBtn);
        add(panel);
        setVisible(true);
    }
}

