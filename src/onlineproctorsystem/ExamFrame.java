/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package onlineproctorsystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.util.Timer;
import java.util.List;
import java.util.Arrays;
import java.text.SimpleDateFormat;

public class ExamFrame extends JFrame {
    private int score = 0, snapshotIndex = 1, timeLeft = 600;
    private final String studentName;
    private final javax.swing.Timer countdownTimer;
    private final javax.swing.Timer snapshotTimer; // Swing-based snapshot timer
    private final JLabel timerLabel = new JLabel("Time Left: 10:00", SwingConstants.LEFT);
    private final List<Question> questions = new ArrayList<>();
    private final List<ButtonGroup> buttonGroups = new ArrayList<>();
    private final List<JRadioButton[]> optionButtonsList = new ArrayList<>();
    private final JPanel questionPanel = new JPanel();
    private final JButton submitBtn = new JButton("Submit");
    private boolean examActive = true;
    private final Timer timer = new Timer();



    public ExamFrame(String studentName) {
        this.studentName = studentName;
        setTitle("Online MCQ Exam");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        getContentPane().setBackground(new Color(248, 251, 255));
        setLayout(new BorderLayout());
        
     addWindowFocusListener(new WindowAdapter() {
    public void windowLostFocus(WindowEvent e) {
        if (examActive) {
            JOptionPane.showMessageDialog(null, "Tab switching detected! You are disqualified.");
            ResultManager.saveResult(studentName, score, "Cheated");
            examActive = false;
            dispose();
            new ResultFrame(score);
        }
        }
        });

        addQuestions();

        // Header UI
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(55, 115, 255));
        header.setPreferredSize(new Dimension(getWidth(), 70));
        JLabel title = new JLabel("MCQ Examination", SwingConstants.CENTER);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        header.add(title, BorderLayout.CENTER);

        JPanel topRight = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        topRight.setOpaque(false);
        JLabel nameLabel = new JLabel("Student: " + studentName + "  ");
        nameLabel.setForeground(Color.WHITE);
        nameLabel.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        timerLabel.setForeground(Color.YELLOW);
        timerLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        topRight.add(timerLabel);
        topRight.add(nameLabel);
        header.add(topRight, BorderLayout.EAST);
        add(header, BorderLayout.NORTH);

        // Question panel
        questionPanel.setLayout(new BoxLayout(questionPanel, BoxLayout.Y_AXIS));
        questionPanel.setBackground(new Color(248, 251, 255));
        JLabel examInfo = new JLabel("Note: You have 20 MCQs. Time: 10 minutes. Don't switch tabs or you'll be disqualified.");
        examInfo.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        examInfo.setForeground(Color.RED);
        examInfo.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        questionPanel.add(examInfo);

        JScrollPane scrollPane = new JScrollPane(questionPanel);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(20, 80, 20, 80));
        scrollPane.getVerticalScrollBar().setUnitIncrement(12);
        add(scrollPane, BorderLayout.CENTER);

     
        submitBtn.setFont(new Font("Segoe UI", Font.BOLD, 20));
        submitBtn.setBackground(new Color(55, 115, 255));
        submitBtn.setForeground(Color.WHITE);
        submitBtn.setPreferredSize(new Dimension(180, 50));
        submitBtn.setFocusPainted(false);
        submitBtn.addActionListener(e -> handleSubmit());

        JPanel bottom = new JPanel();
        bottom.setBackground(new Color(248, 251, 255));
        bottom.add(submitBtn);
        add(bottom, BorderLayout.SOUTH);

        renderAllQuestions();
        snapshotTimer = new javax.swing.Timer(15000, e -> {
            System.out.println("Taking snapshot " + snapshotIndex);
            WebcamUtility.captureImage(studentName, snapshotIndex++);
        });
        snapshotTimer.setInitialDelay(15000); // first delay 1 minute
        snapshotTimer.start();
        countdownTimer = new javax.swing.Timer(1000, e -> updateTimer());
        countdownTimer.start();

        setVisible(true);
    }

    private void updateTimer() {
        timeLeft--;
        int minutes = timeLeft / 60;
        int seconds = timeLeft % 60;
        timerLabel.setText(String.format("Time Left: %02d:%02d", minutes, seconds));
        if (timeLeft <= 0) {
            countdownTimer.stop();
            snapshotTimer.stop();
            JOptionPane.showMessageDialog(this, "Time is up! Your exam will be submitted.");
            handleSubmit();
        }
    }

    private void addQuestions() {
        questions.add(new Question("What is the capital of France?", new String[]{"London", "Paris", "Rome", "Berlin"}, 1));
        questions.add(new Question("Which language runs in a browser?", new String[]{"C", "Java", "Python", "JavaScript"}, 3));
        questions.add(new Question("2 + 2 * 2 = ?", new String[]{"6", "8", "4", "10"}, 0));
        questions.add(new Question("What is H2O?", new String[]{"Hydrogen", "Oxygen", "Water", "Salt"}, 2));
        questions.add(new Question("Which one is not a programming language?", new String[]{"HTML", "Python", "Java", "C++"}, 0));
        questions.add(new Question("Who is founder of Microsoft?", new String[]{"Elon Musk", "Bill Gates", "Steve Jobs", "Mark Zuckerberg"}, 1));
        questions.add(new Question("CPU stands for?", new String[]{"Central Processing Unit", "Computer Power Unit", "Central Performance Unit", "None"}, 0));
        questions.add(new Question("Which one is an operating system?", new String[]{"Google", "Linux", "Java", "Chrome"}, 1));
        questions.add(new Question("Which is used for styling web pages?", new String[]{"HTML", "JQuery", "CSS", "XML"}, 2));
        questions.add(new Question("5 + 7 = ?", new String[]{"10", "12", "14", "11"}, 1));
        questions.add(new Question("Who wrote 'Hamlet'?", new String[]{"Shakespeare", "Milton", "Homer", "Newton"}, 0));
        questions.add(new Question("What is the square root of 16?", new String[]{"2", "8", "4", "6"}, 2));
        questions.add(new Question("Which gas do plants absorb?", new String[]{"Oxygen", "Carbon Dioxide", "Hydrogen", "Nitrogen"}, 1));
        questions.add(new Question("Which one is a planet?", new String[]{"Sun", "Moon", "Earth", "Pluto"}, 2));
        questions.add(new Question("RAM is a type of?", new String[]{"Storage", "Memory", "Software", "Hardware"}, 1));
        questions.add(new Question("Which keyword is used to inherit a class in Java?", new String[]{"this", "import", "extends", "implements"}, 2));
        questions.add(new Question("Which symbol is used to comment in Java?", new String[]{"//", "/*", "#", "$"}, 0));
        questions.add(new Question("What is 9 * 9?", new String[]{"81", "72", "99", "108"}, 0));
        questions.add(new Question("Email stands for?", new String[]{"Electronic Mail", "Easy Mail", "Express Mail", "None"}, 0));
        questions.add(new Question("Which is used to create apps?", new String[]{"Excel", "Photoshop", "Android Studio", "Word"}, 2));
    }

    private void renderAllQuestions() {
        for (int i = 0; i < questions.size(); i++) {
            Question q = questions.get(i);
            JPanel qPanel = new JPanel();
            qPanel.setLayout(new BoxLayout(qPanel, BoxLayout.Y_AXIS));
            qPanel.setBackground(Color.WHITE);
            qPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 220, 255)),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)));

            JLabel qLabel = new JLabel("Q" + (i + 1) + ": " + q.text);
            qLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
            qPanel.add(qLabel);

            ButtonGroup group = new ButtonGroup();
            JRadioButton[] optionBtns = new JRadioButton[4];

            for (int j = 0; j < 4; j++) {
                optionBtns[j] = new JRadioButton(q.choices[j]);
                optionBtns[j].setFont(new Font("Segoe UI", Font.PLAIN, 14));
                optionBtns[j].setBackground(Color.WHITE);
                optionBtns[j].setFocusPainted(false);
                group.add(optionBtns[j]);
                qPanel.add(optionBtns[j]);
            }

            optionButtonsList.add(optionBtns);
            buttonGroups.add(group);
            questionPanel.add(Box.createVerticalStrut(10));
            questionPanel.add(qPanel);
        }

        questionPanel.revalidate();
        questionPanel.repaint();
    }

   private void handleSubmit() {
    for (int i = 0; i < questions.size(); i++) {
        Question q = questions.get(i);
        JRadioButton[] buttons = optionButtonsList.get(i);
        for (int j = 0; j < 4; j++) {
            if (buttons[j].isSelected() && j == q.correctIndex) {
                score++;
            }
        }
    }
    examActive = false; 
    timer.cancel();
    countdownTimer.stop();
    ResultManager.saveResult(studentName, score, "Legit");
    dispose();
    new ResultFrame(score);
}
}

