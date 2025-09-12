package program;
import java.util.*;

public class PasswordCheck {

    public static void main(String[] args) {
        final String password = "Aditya";
        Scanner sc = new Scanner(System.in);

        int attempts = 0;
        boolean accessGranted = false;

        while (attempts < 3) {
            System.out.print("Enter your password: ");
            String input = sc.nextLine();
            attempts++;

            if (input.equals(password)) {
                accessGranted = true;
                break;
            } else {
                System.out.println("Incorrect password. Try again!");
                System.out.println("Attempts left = " + (3 - attempts));
            }
        }

        if (accessGranted) {
            System.out.println("Access granted. Welcome!");
        } else {
            System.out.println("Access denied. Too many failed attempts.");
        }

        sc.close(); // Always good practice to close Scanner
    }
}
