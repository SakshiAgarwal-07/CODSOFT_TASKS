package Task3_Quiz;

import javax.swing.*;
import java.awt.*;
import java.util.*;

public class QuizGUI extends JFrame {

    static class Question {
        String question;
        String[] options;
        int answer;

        Question(String question, String[] options, int answer) {
            this.question = question;
            this.options = options;
            this.answer = answer;
        }
    }

    private final java.util.List<Question> questionBank = new ArrayList<>();
    private java.util.List<Question> quizQuestions;

    private int currentQuestion = 0;
    private int score = 0;
    private int timeLeft = 15;

    private JLabel questionLabel, timerLabel, progressLabel;
    private JProgressBar timerBar;
    private JButton[] optionButtons = new JButton[4];
    private javax.swing.Timer timer;

    public QuizGUI() {
        setTitle("Random Tech Quiz");
        setSize(750, 550);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(15, 15));

        addQuestions();

        JPanel header = new JPanel(new GridLayout(2, 1, 5, 5));
        progressLabel = new JLabel("", SwingConstants.CENTER);
        timerLabel = new JLabel("", SwingConstants.CENTER);

        header.add(progressLabel);
        header.add(timerLabel);
        add(header, BorderLayout.NORTH);

        JPanel center = new JPanel(new GridLayout(6, 1, 12, 12));
        center.setBorder(BorderFactory.createEmptyBorder(20, 35, 20, 35));

        questionLabel = new JLabel("", SwingConstants.CENTER);
        questionLabel.setFont(new Font("Arial", Font.BOLD, 20));
        center.add(questionLabel);

        timerBar = new JProgressBar(0, 15);
        center.add(timerBar);

        for (int i = 0; i < 4; i++) {
            final int selected = i;
            optionButtons[i] = new JButton();
            optionButtons[i].setFont(new Font("Arial", Font.PLAIN, 16));
            optionButtons[i].setFocusPainted(false);
            optionButtons[i].addActionListener(e -> checkAnswer(selected));
            center.add(optionButtons[i]);
        }

        add(center, BorderLayout.CENTER);

        startNewQuiz();
        setVisible(true);
    }

    private void addQuestions() {

        questionBank.add(new Question("Which keyword is used to inherit a class in Java?",
                new String[]{"implements", "extends", "inherits", "super"}, 1));

        questionBank.add(new Question("Which collection does not allow duplicate elements?",
                new String[]{"List", "Set", "ArrayList", "LinkedList"}, 1));

        questionBank.add(new Question("Which method is the entry point of Java?",
                new String[]{"start()", "run()", "main()", "execute()"}, 2));

        questionBank.add(new Question("Which data structure follows FIFO?",
                new String[]{"Stack", "Queue", "Tree", "Graph"}, 1));

        questionBank.add(new Question("Which data structure follows LIFO?",
                new String[]{"Queue", "Array", "Stack", "Linked List"}, 2));

        questionBank.add(new Question("Which SQL command retrieves data?",
                new String[]{"INSERT", "UPDATE", "SELECT", "DELETE"}, 2));

        questionBank.add(new Question("Which SQL clause filters rows?",
                new String[]{"ORDER BY", "WHERE", "GROUP BY", "JOIN"}, 1));

        questionBank.add(new Question("Which key uniquely identifies a database row?",
                new String[]{"Foreign Key", "Primary Key", "Candidate Key", "Composite Key"}, 1));

        questionBank.add(new Question("Which OOP concept hides internal implementation?",
                new String[]{"Inheritance", "Polymorphism", "Encapsulation", "Abstraction"}, 2));

        questionBank.add(new Question("Which OOP feature allows the same method name with different parameters?",
                new String[]{"Overloading", "Overriding", "Inheritance", "Abstraction"}, 0));

        questionBank.add(new Question("What is the full form of DBMS?",
                new String[]{"Database Management System", "Data Backup Management Software",
                        "Digital Base Management System", "Database Machine System"}, 0));

        questionBank.add(new Question("Which normal form removes partial dependency?",
                new String[]{"1NF", "2NF", "3NF", "BCNF"}, 1));

        questionBank.add(new Question("Which operating system component manages processes?",
                new String[]{"Compiler", "Kernel", "Browser", "Editor"}, 1));

        questionBank.add(new Question("Which scheduling algorithm uses time slices?",
                new String[]{"FCFS", "SJF", "Round Robin", "Priority"}, 2));

        questionBank.add(new Question("Which protocol is used to transfer web pages securely?",
                new String[]{"HTTP", "FTP", "HTTPS", "SMTP"}, 2));

        questionBank.add(new Question("What does IP stand for?",
                new String[]{"Internet Protocol", "Internal Program",
                        "Integrated Process", "Internet Program"}, 0));

        questionBank.add(new Question("Which HTML tag creates a hyperlink?",
                new String[]{"<p>", "<a>", "<h1>", "<img>"}, 1));

        questionBank.add(new Question("Which CSS property changes text color?",
                new String[]{"font-size", "background", "color", "margin"}, 2));

        questionBank.add(new Question("What is the average time complexity of binary search?",
                new String[]{"O(n)", "O(log n)", "O(n²)", "O(1)"}, 1));

        questionBank.add(new Question("Which data structure is used in BFS?",
                new String[]{"Stack", "Queue", "Heap", "Tree"}, 1));
    }

    private void startNewQuiz() {
        currentQuestion = 0;
        score = 0;

        java.util.List<Question> shuffled = new ArrayList<>(questionBank);
        Collections.shuffle(shuffled);

        quizQuestions = new ArrayList<>(shuffled.subList(0, 5));

        showQuestion();
    }

    private void showQuestion() {

        if (currentQuestion >= quizQuestions.size()) {
            showResult();
            return;
        }

        Question q = quizQuestions.get(currentQuestion);

        questionLabel.setText("<html><div style='text-align:center;width:600px'>"
                + q.question + "</div></html>");

        progressLabel.setText("Question " + (currentQuestion + 1) + " of 5");

        for (int i = 0; i < 4; i++) {
            optionButtons[i].setText(q.options[i]);
            optionButtons[i].setEnabled(true);
        }

        timeLeft = 15;
        timerBar.setValue(15);
        timerLabel.setText("Time Left: 15 seconds");

        if (timer != null) timer.stop();

        timer = new javax.swing.Timer(1000, e -> {
            timeLeft--;
            timerBar.setValue(timeLeft);
            timerLabel.setText("Time Left: " + timeLeft + " seconds");

            if (timeLeft <= 0) {
                timer.stop();
                currentQuestion++;
                showQuestion();
            }
        });

        timer.start();
    }

    private void checkAnswer(int selected) {
        if (timer != null) timer.stop();

        Question q = quizQuestions.get(currentQuestion);

        if (selected == q.answer) {
            score++;
            JOptionPane.showMessageDialog(this, "Correct Answer!");
        } else {
            JOptionPane.showMessageDialog(this,
                    "Incorrect!\nCorrect Answer: " + q.options[q.answer]);
        }

        currentQuestion++;
        showQuestion();
    }

    private void showResult() {
        if (timer != null) timer.stop();

        int choice = JOptionPane.showConfirmDialog(
                this,
                "Quiz Completed!\n\nYour Score: " + score + "/5"
                        + "\n\nStart a new random quiz?",
                "Quiz Result",
                JOptionPane.YES_NO_OPTION
        );

        if (choice == JOptionPane.YES_OPTION) {
            startNewQuiz();
        } else {
            dispose();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(QuizGUI::new);
    }
}

