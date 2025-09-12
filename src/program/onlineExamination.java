 package program;

import java.util.*;

public class onlineExamination {
    static String username = "user1";
    static String password = "Pass@123";
    static Scanner sc = new Scanner(System.in);
    static volatile boolean timeUp = false; 
    public static void main(String[] args) {
        if (login()) {
            menu();
        } else {
            System.out.println("Enter correct username and password");
        }
    }

    static boolean login() {
        System.out.print("Enter your user name: ");
        String name = sc.next();
        System.out.print("Enter your password: ");
        String pass = sc.next();
        return name.equals(username) && pass.equals(password);
    }

    static void menu() {
        int choice;
        do {
            System.out.println("\n=> Online Examination");
            System.out.println("1. Update Profile and Password");
            System.out.println("2. Attend MCQ Exam");
            System.out.println("3. Logout");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    updateProfile();
                    break;
                case 2:
                    exam();
                    break;
                case 3:
                    System.out.println("Logging Out...! Thank you.");
                    break;
                default:
                    System.out.println("Invalid choice, try again.");
            }
        } while (choice != 3);
    }

    static void updateProfile() {
        System.out.print("Enter updated username: ");
        username = sc.next();
        System.out.print("Enter updated password: ");
        password = sc.next();
        System.out.println("Data update sucesfully..");
    }

    static void exam() {
        int score = 0;
        String[] questions = {
            "Q1. Which of the following is not a Java feature?\n1. Object-Oriented\n2. Use of Pointers\n3. Portable\n4. Dynamic",
            "Q2. Java is a: \n1. Programming Language\n2. OS\n3. Database\n4. None",
            "Q3. Which keyword is used to inherit a class in Java?\n1. super\n2. this\n3. extends\n4. import"
        };
        int[] answers = {2, 1, 3};

        System.out.println("\nExam started! You have 30 seconds.");

        // Timer thread
        Thread timer = new Thread(() -> {
            try {
                Thread.sleep(30000); // 30 seconds
                timeUp = true;
                System.out.println("\n Time is up! Auto submitting...");
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });
        timer.start();

        for (int i = 0; i < questions.length; i++) {
            if (timeUp) break; 

            System.out.println("\n" + questions[i]);
            System.out.print("Your answer: ");

            // Wait for user input safely
            while (!sc.hasNextInt()) {
                if (timeUp) break;
            }
            if (timeUp) break;

            int ans = sc.nextInt();
            if (ans == answers[i]) {
                score++;
            }
        }

        System.out.println("\nExam finished!");
        System.out.println("Your Score: " + score);
    }
}
