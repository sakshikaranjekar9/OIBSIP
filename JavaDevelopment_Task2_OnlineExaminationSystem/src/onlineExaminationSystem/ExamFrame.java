package onlineExaminationSystem;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class ExamFrame extends JFrame {

    private User user;

    private List<Question> questions;

    private int currentQuestion = 0;

    private JLabel questionNumberLabel;
    private JLabel questionLabel;
    private JLabel timerLabel;
    private JPanel contentPane;
    
    private JRadioButton optionA;
    private JRadioButton optionB;
    private JRadioButton optionC;
    private JRadioButton optionD;

    private ButtonGroup optionGroup;

    private JButton previousButton;
    private JButton nextButton;
    private JButton submitButton;

    private Timer timer;

    private int remainingSeconds = 30 * 60;

    private long examStartTime;

    public ExamFrame(User user) {

        this.user = user;

        createQuestions();

        examStartTime = System.currentTimeMillis();

        createGUI();

        startTimer();

        showQuestion();

        setVisible(true);
    }

    private void createQuestions() {

        questions = new ArrayList<>();

     // Question 1
        questions.add(
            new Question(
                "Which language is mainly used for Android development?",
                new String[] {
                    "Java",
                    "HTML",
                    "CSS",
                    "SQL"
                },
                0
            )
        );

        // Question 2
        questions.add(
            new Question(
                "Which keyword is used to inherit a class in Java?",
                new String[] {
                    "this",
                    "extends",
                    "implements",
                    "super"
                },
                1
            )
        );

        // Question 3
        questions.add(
            new Question(
                "Which component is used for single-line text input in Swing?",
                new String[] {
                    "JTextField",
                    "JTextArea",
                    "JLabel",
                    "JButton"
                },
                0
            )
        );

        // Question 4
        questions.add(
            new Question(
                "Which method is the starting point of a Java application?",
                new String[] {
                    "start()",
                    "run()",
                    "main()",
                    "execute()"
                },
                2
            )
        );

        // Question 5
        questions.add(
            new Question(
                "Which Swing component is used to create a button?",
                new String[] {
                    "JLabel",
                    "JButton",
                    "JFrame",
                    "JPanel"
                },
                1
            )
        );

        // Question 6
        questions.add(
            new Question(
                "Which collection does not allow duplicate elements?",
                new String[] {
                    "List",
                    "ArrayList",
                    "Set",
                    "Vector"
                },
                2
            )
        );

        // Question 7
        questions.add(
            new Question(
                "Which keyword is used to create an object in Java?",
                new String[] {
                    "class",
                    "new",
                    "object",
                    "create"
                },
                1
            )
        );

        // Question 8
        questions.add(
            new Question(
                "Which exception occurs when dividing an integer by zero?",
                new String[] {
                    "IOException",
                    "NullPointerException",
                    "ArithmeticException",
                    "SQLException"
                },
                2
            )
        );

        // Question 9
        questions.add(
            new Question(
                "Which Swing class represents a window?",
                new String[] {
                    "JFrame",
                    "JButton",
                    "JLabel",
                    "JTextField"
                },
                0
            )
        );

        // Question 10
        questions.add(
            new Question(
                "Which keyword is used to define a constant variable?",
                new String[] {
                    "static",
                    "constant",
                    "final",
                    "const"
                },
                2
            )
        );

        // Question 11
        questions.add(
            new Question(
                "Which keyword is used to define a class in Java?",
                new String[] {
                    "define",
                    "class",
                    "struct",
                    "object"
                },
                1
            )
        );

        // Question 12
        questions.add(
            new Question(
                "Which keyword is used to implement an interface?",
                new String[] {
                    "extends",
                    "inherits",
                    "implements",
                    "interface"
                },
                2
            )
        );

        // Question 13
        questions.add(
            new Question(
                "Which Swing component is used to display text that cannot be edited?",
                new String[] {
                    "JLabel",
                    "JTextField",
                    "JButton",
                    "JCheckBox"
                },
                0
            )
        );

        // Question 14
        questions.add(
            new Question(
                "Which layout manager arranges components in rows and columns?",
                new String[] {
                    "BorderLayout",
                    "FlowLayout",
                    "GridLayout",
                    "CardLayout"
                },
                2
            )
        );

        // Question 15
        questions.add(
            new Question(
                "Which Swing component allows only one option to be selected from a group?",
                new String[] {
                    "JCheckBox",
                    "JRadioButton",
                    "JTextField",
                    "JLabel"
                },
                1
            )
        );

        // Question 16
        questions.add(
            new Question(
                "Which class is used to group JRadioButtons?",
                new String[] {
                    "ButtonGroup",
                    "RadioGroup",
                    "GroupButton",
                    "ButtonPanel"
                },
                0
            )
        );

        // Question 17
        questions.add(
            new Question(
                "Which Swing class is used to create a timer?",
                new String[] {
                    "Timer",
                    "SwingTimer",
                    "JTimer",
                    "TimeCounter"
                },
                0
            )
        );

        // Question 18
        questions.add(
            new Question(
                "Which method is used to make a JFrame visible?",
                new String[] {
                    "showFrame()",
                    "display()",
                    "setVisible(true)",
                    "open()"
                },
                2
            )
        );

        // Question 19
        questions.add(
            new Question(
                "Which concept allows the same method name to have different forms?",
                new String[] {
                    "Inheritance",
                    "Polymorphism",
                    "Encapsulation",
                    "Abstraction"
                },
                1
            )
        );

        // Question 20
        questions.add(
            new Question(
                "Which OOP concept hides internal implementation details?",
                new String[] {
                    "Inheritance",
                    "Polymorphism",
                    "Abstraction",
                    "Compilation"
                },
                2
            )
        );

        // Question 21
        questions.add(
            new Question(
                "Which access modifier allows access only within the same class?",
                new String[] {
                    "public",
                    "protected",
                    "private",
                    "default"
                },
                2
            )
        );

        // Question 22
        questions.add(
            new Question(
                "Which keyword refers to the current object?",
                new String[] {
                    "super",
                    "this",
                    "self",
                    "current"
                },
                1
            )
        );

        // Question 23
        questions.add(
            new Question(
                "Which keyword is used to call the parent class constructor?",
                new String[] {
                    "this",
                    "parent",
                    "super",
                    "base"
                },
                2
            )
        );

        // Question 24
        questions.add(
            new Question(
                "Which exception occurs when accessing a method using a null reference?",
                new String[] {
                    "ArithmeticException",
                    "IOException",
                    "NullPointerException",
                    "SQLException"
                },
                2
            )
        );

        // Question 25
        questions.add(
            new Question(
                "Which Java keyword is used to handle exceptions?",
                new String[] {
                    "try",
                    "check",
                    "error",
                    "handle"
                },
                0
            )
        );

        // Question 26
        questions.add(
            new Question(
                "Which block is always executed whether an exception occurs or not?",
                new String[] {
                    "catch",
                    "try",
                    "finally",
                    "throw"
                },
                2
            )
        );

        // Question 27
        questions.add(
            new Question(
                "Which class is the parent class of all Java classes?",
                new String[] {
                    "Main",
                    "Object",
                    "Class",
                    "Parent"
                },
                1
            )
        );

        // Question 28
        questions.add(
            new Question(
                "Which data type is used to store true or false values?",
                new String[] {
                    "int",
                    "boolean",
                    "String",
                    "double"
                },
                1
            )
        );

        // Question 29
        questions.add(
            new Question(
                "Which class is commonly used to take keyboard input in Java?",
                new String[] {
                    "Scanner",
                    "InputReader",
                    "Keyboard",
                    "ReaderInput"
                },
                0
            )
        );

        // Question 30
        questions.add(
            new Question(
                "Which Swing layout is useful for switching between different screens?",
                new String[] {
                    "FlowLayout",
                    "BorderLayout",
                    "CardLayout",
                    "GridLayout"
                },
                2
            )
        );
    }

    private void createGUI() {

        setTitle("Online Examination System - Exam");

        setSize(754, 539);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(
                WindowConstants.DO_NOTHING_ON_CLOSE
        );

        addWindowListener(
                new java.awt.event.WindowAdapter() {

                    @Override
                    public void windowClosing(
                            java.awt.event.WindowEvent e) {

                        confirmQuit();
                    }
                }
        );

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(null);

        // Title
        JLabel titleLabel = new JLabel("ONLINE EXAMINATION");
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 24));
        titleLabel.setBounds(270, 20, 300, 30);
        mainPanel.add(titleLabel);

        // Student name
        JLabel studentLabel = new JLabel("Student: " + user.getDisplayName());
        studentLabel.setFont(new Font("SansSerif", Font.BOLD, 11));
        studentLabel.setBounds(30, 70, 250, 25);
        mainPanel.add(studentLabel);

        // Timer
        timerLabel = new JLabel("Time: 30:00");
        timerLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
        timerLabel.setBounds(620, 65, 120, 30);
        mainPanel.add(timerLabel);

        // Question number
        questionNumberLabel = new JLabel();
        questionNumberLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        questionNumberLabel.setBounds(30, 120, 200, 30);
        mainPanel.add(questionNumberLabel);

        // Question
        questionLabel = new JLabel();
        questionLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        questionLabel.setBounds(30, 160, 700, 40);
        mainPanel.add(questionLabel);

        // Options
        optionA = new JRadioButton();
        optionA.setFont(new Font("SansSerif", Font.PLAIN, 12));
        optionB = new JRadioButton();
        optionB.setFont(new Font("SansSerif", Font.PLAIN, 12));
        optionC = new JRadioButton();
        optionC.setFont(new Font("SansSerif", Font.PLAIN, 12));
        optionD = new JRadioButton();
        optionD.setFont(new Font("SansSerif", Font.PLAIN, 12));

        optionA.setBounds(50, 220, 650, 30);
        optionB.setBounds(50, 260, 650, 30);
        optionC.setBounds(50, 300, 650, 30);
        optionD.setBounds(50, 340, 650, 30);

        mainPanel.add(optionA);
        mainPanel.add(optionB);
        mainPanel.add(optionC);
        mainPanel.add(optionD);

        // Button group
        optionGroup = new ButtonGroup();
        optionGroup.add(optionA);
        optionGroup.add(optionB);
        optionGroup.add(optionC);
        optionGroup.add(optionD);

        // Previous
        previousButton = new JButton("Previous");
        previousButton.setFont(new Font("SansSerif", Font.BOLD, 15));
        previousButton.setBounds(80, 410, 120, 35);
        mainPanel.add(previousButton);

        // Next
        nextButton = new JButton("Next");
        nextButton.setFont(new Font("SansSerif", Font.BOLD, 15));
        nextButton.setBounds(220, 410, 120, 35);
        mainPanel.add(nextButton);

        // Submit
        submitButton = new JButton("Submit Exam");
        submitButton.setFont(new Font("SansSerif", Font.BOLD, 15));
        submitButton.setBounds(500, 410, 150, 35);
        mainPanel.add(submitButton);

        previousButton.addActionListener(e -> previousQuestion());

        nextButton.addActionListener(e -> nextQuestion());

        submitButton.addActionListener(e -> confirmSubmit());

        getContentPane().add(mainPanel);
    }

    private void showQuestion() {

        Question question = questions.get(currentQuestion);

        questionNumberLabel.setText("Question " + (currentQuestion + 1) + " of " + questions.size());

        questionLabel.setText("<html>" + question.getQuestion() + "</html>");

        String[] options = question.getOptions();

        optionA.setText("A. " + options[0]);
        optionB.setText("B. " + options[1]);
        optionC.setText("C. " + options[2]);
        optionD.setText("D. " + options[3]);

        optionGroup.clearSelection();

        int selected = question.getSelectedAnswer();

        if (selected == 0) {
            optionA.setSelected(true);
        } else if (selected == 1) {
            optionB.setSelected(true);
        } else if (selected == 2) {
            optionC.setSelected(true);
        } else if (selected == 3) {
            optionD.setSelected(true);
        }

        previousButton.setEnabled(currentQuestion > 0);

        nextButton.setEnabled(currentQuestion < questions.size() - 1);
    }

    private void saveAnswer() {

        int answer = -1;

        if (optionA.isSelected()) {
            answer = 0;
        } else if (optionB.isSelected()) {
            answer = 1;
        } else if (optionC.isSelected()) {
            answer = 2;
        } else if (optionD.isSelected()) {
            answer = 3;
        }

        questions.get(currentQuestion).setSelectedAnswer(answer);
    }

    private void nextQuestion() {

        saveAnswer();

        if (currentQuestion < questions.size() - 1) {

            currentQuestion++;

            showQuestion();
        }
    }

    private void previousQuestion() {

        saveAnswer();

        if (currentQuestion > 0) {

            currentQuestion--;

            showQuestion();
        }
    }

    private void startTimer() {

        timer = new Timer(1000,e -> updateTimer());

        timer.start();
    }

    private void updateTimer() {

        remainingSeconds--;

        int minutes = remainingSeconds / 60;
        int seconds = remainingSeconds % 60;

        timerLabel.setText(String.format("Time: %02d:%02d",minutes,seconds));

        if (remainingSeconds <= 0) {

            timer.stop();

            JOptionPane.showMessageDialog(this, "Time is up! Your exam will be submitted automatically.", "Time Up", JOptionPane.INFORMATION_MESSAGE);

            submitExam();
        }
    }

    private void confirmSubmit() {

        saveAnswer();

        int result = JOptionPane.showConfirmDialog(this, "Are you sure you want to submit the exam?", "Confirm Submission", JOptionPane.YES_NO_OPTION);

        if (result == JOptionPane.YES_OPTION) {

            submitExam();
        }
    }

    private void confirmQuit() {

        int result = JOptionPane.showConfirmDialog(this, "Are you sure you want to quit?", "Quit Exam", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);

        if (result == JOptionPane.YES_OPTION) {

            if (timer != null) {
                timer.stop();
            }

            System.exit(0);
        }
    }

    private void submitExam() {

        saveAnswer();

        if (timer != null) {
            timer.stop();
        }

        long elapsedMillis = System.currentTimeMillis() - examStartTime;

        long timeTakenSeconds = elapsedMillis / 1000;

        dispose();

        new ResultFrame(user,questions,timeTakenSeconds);
    }
}