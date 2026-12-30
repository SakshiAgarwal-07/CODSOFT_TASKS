package Task3_Quiz;

import java.util.Scanner;


import java.util.Scanner;
import java.util.concurrent.*;
import java.io.*;

public class Quiz_Application {

    public static void main(String[] args) throws InterruptedException {

        Scanner sc = new Scanner(System.in);
        BlockingQueue<String> inputQueue = new LinkedBlockingQueue<>();

        Thread inputThread = new Thread(() -> {
            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(System.in));

            try {
                String line;
                while ((line = reader.readLine()) != null) {
                    inputQueue.put(line);
                }
            } catch (Exception e) {
                // Input ended
            }
        });

        inputThread.setDaemon(true);
        inputThread.start();

        String[] questions = {
                "Which language is used for Android development?",
                "What is the size of an int in Java?",
                "Which keyword is used to inherit a class?",
                "Which data structure follows FIFO?",
                "Which method is the entry point of Java?"
        };

        String[][] options = {
                {"1. Java", "2. HTML", "3. CSS", "4. SQL"},
                {"1. 2 bytes", "2. 4 bytes", "3. 8 bytes", "4. 1 byte"},
                {"1. implements", "2. extends", "3. inherits", "4. super"},
                {"1. Stack", "2. Queue", "3. Tree", "4. Array"},
                {"1. start()", "2. run()", "3. main()", "4. execute()"}
        };

        int[] answers = {1, 2, 2, 2, 3};
        int score = 0;

        for (int i = 0; i < questions.length; i++) {

            System.out.println("\n" + questions[i]);

            for (String option : options[i]) {
                System.out.println(option);
            }

            System.out.println("Enter answer within 15 seconds:");

            String input = inputQueue.poll(15, TimeUnit.SECONDS);

            if (input == null) {
                System.out.println("Time is up!");
                continue;
            }

            try {
                if (Integer.parseInt(input) == answers[i]) {
                    System.out.println("Correct!");
                    score++;
                } else {
                    System.out.println("Incorrect!");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid answer!");
            }
        }

        System.out.println("\n===== QUIZ RESULT =====");
        System.out.println("Total Questions: 5");
        System.out.println("Correct Answers: " + score);
        System.out.println("Final Score: " + score + "/5");

        sc.close();
    }
}