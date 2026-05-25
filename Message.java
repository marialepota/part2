
package com.mycompany.message;
import java.util.Random;

public class Message {
    private String messageId;
    private int messageNumber;
    private String recipient;
    private String message;
    private String messageHash;

    public Message(int messageNumber, String recipient, String message) {
        this.messageNumber = messageNumber;
        this.recipient = recipient;
        this.message = message;

        this.messageId = generateMessageId();
        this.messageHash = createMessageHash();
    }

    // 10-digit message ID
    public String generateMessageId() {
        Random rand = new Random();
        long id = 1000000000L + (long)(rand.nextDouble() * 9000000000L);
        return String.valueOf(id);
    }

    // ensures recipient starts with + and max 10 chars
    public static boolean checkRecipient(String number) {
        return number.startsWith("+") && number.length() <= 10;
    }

    // hash = first 2 digits of ID + message number
    public String createMessageHash() {
        String firstTwo = messageId.substring(0, 2);
        return (firstTwo + ":" + messageNumber + ":" + message.replaceAll(" ", "")).toUpperCase();
    }

    public String getMessageId() {
        return messageId;
    }

    public String getRecipient() {
        return recipient;
    }

    public String getMessage() {
        return message;
    }

}

    