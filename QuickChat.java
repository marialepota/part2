

package com.mycompany.quickchat;

    import java.util.Scanner;

public class QuickChat {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // LOGIN
        System.out.println("=== LOGIN ===");

        System.out.print("Enter username: ");
        String username = input.nextLine();

        System.out.print("Enter password: ");
        String password = input.nextLine();

        if (!validateUsername(username) || !validatePassword(password)) {
            System.out.println("Invalid login details. Exiting...");
            return;
        }

        System.out.println("\nWelcome to QuickChat!");

        MessageService service = new MessageService();

        System.out.print("How many messages do you want to send? ");
        service.setMaxMessages(input.nextInt());
        input.nextLine(); // clear buffer

        int choice;

        do {
            System.out.println("\n1. Send Message");
            System.out.println("2. Show Recently Sent Messages");
            System.out.println("3. Quit");

            System.out.print("Choose option: ");
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1:
                    service.sendMessage(input);
                    break;

                case 2:
                    service.printMessages();
                    break;

                case 3:
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid option");
            }

        } while (choice != 3);
    }

    // username must contain underscore + max 5 characters
    public static boolean validateUsername(String username) {
        return username.length() <= 5 && username.contains("_");
    }

    // password rules: 8 chars, uppercase, number, special char
    public static boolean validatePassword(String password) {

        if (password.length() < 8) return false;

        boolean hasUpper = false;
        boolean hasDigit = false;
        boolean hasSpecial = false;

        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) hasUpper = true;
            else if (Character.isDigit(c)) hasDigit = true;
            else if (!Character.isLetterOrDigit(c)) hasSpecial = true;
        }

        return hasUpper && hasDigit && hasSpecial;
    }
}
    

