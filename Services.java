
package com.mycompany.services;
import java.util.ArrayList;
import java.util.Scanner;

public class MessageService {

    private ArrayList<Message> messages = new ArrayList<>();
    private int messageCount = 0;
    private int maxMessages;

    public void setMaxMessages(int max) {
        this.maxMessages = max;
    }

    public void sendMessage(Scanner input) {

        if (messageCount >= maxMessages) {
            System.out.println("Message limit reached!");
            return;
        }

        System.out.print("Enter recipient number (+27...): ");
        String recipient = input.nextLine();

        if (!Message.checkRecipient(recipient)) {
            System.out.println("Invalid recipient number!");
            return;
        }

        System.out.print("Enter message (max 250 chars): ");
        String text = input.nextLine();

        if (text.length() > 250) {
            System.out.println("Please enter a message of less than 250 characters");
            return;
        }

        messageCount++;

        Message msg = new Message(messageCount, recipient, text);

        System.out.println("\nMessage created!");
        System.out.println("1. Send");
        System.out.println("2. Store");
        System.out.println("3. Discard");

        int choice = input.nextInt();
        input.nextLine();

        switch (choice) {
            case 1:
                messages.add(msg);
                System.out.println("Message successfully sent!");
                displayMessage(msg);
                break;

            case 2:
                System.out.println("Message successfully stored (JSON not implemented yet)");
                break;

            case 3:
                System.out.println("Message discarded");
                break;
        }
    }

    public void printMessages() {
        System.out.println("\n--- SENT MESSAGES ---");

        for (Message m : messages) {
            displayMessage(m);
        }

        System.out.println("Total messages sent: " + messages.size());
    }

    private void displayMessage(Message m) {
        System.out.println("ID: " + m.getMessageId());
        System.out.println("HASH: " + m.getMessageHash());
        System.out.println("RECIPIENT: " + m.getRecipient());
        System.out.println("MESSAGE: " + m.getMessage());
        System.out.println("------------------------");
    }
}