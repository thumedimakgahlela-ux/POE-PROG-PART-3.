/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author Thumedi
 */

 

public class MessageManager {

    
    
   
    static ArrayList<String> sentMessages = new ArrayList<>();
    static ArrayList<String> disregardedMessages = new ArrayList<>();
    static ArrayList<String> storedMessages = new ArrayList<>();
    
    // These parallel arrays store additional info for stored messages
    static ArrayList<String> messageHashes = new ArrayList<>();
    static ArrayList<String> messageIds = new ArrayList<>();
    static ArrayList<String> storedRecipients = new ArrayList<>();

    
    
    public static void main(String[] args) {
        
        loadMessagesFromJson("messages.json");
        
        // Show the main menu
        showMainMenu();
    }

   
    
    static void loadMessagesFromJson(String filename) {
        try {
            // Read the entire file into a string
            BufferedReader reader = new BufferedReader(new FileReader(filename));
            StringBuilder jsonContent = new StringBuilder();
            String line;
            
            while ((line = reader.readLine()) != null) {
                jsonContent.append(line);
            }
            reader.close();
            
            String json = jsonContent.toString();
            
            
            String[] messageBlocks = json.split("\\{");
            
            for (String block : messageBlocks) {
                if (block.contains("messageId")) {
                    
                    String messageId = extractValue(block, "messageId");
                    String recipient = extractValue(block, "recipient");
                    String message = extractValue(block, "message");
                    String flag = extractValue(block, "flag");
                    
                    
                    String hash = generateHash(message);
                    
                   
                    if (flag.equalsIgnoreCase("Sent")) {
                        sentMessages.add(message);
                    } 
                    else if (flag.equalsIgnoreCase("Disregard")) {
                        disregardedMessages.add(message);
                    } 
                    else if (flag.equalsIgnoreCase("Stored")) {
                        storedMessages.add(message);
                        storedRecipients.add(recipient);
                        messageHashes.add(hash);
                        messageIds.add(messageId);
                    }
                }
            }
            
            System.out.println("Messages loaded successfully!");
            System.out.println("Sent: " + sentMessages.size());
            System.out.println("Stored: " + storedMessages.size());
            System.out.println("Disregarded: " + disregardedMessages.size());
            System.out.println();
            
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }

    
    static String extractValue(String json, String key) {
        // Find the key in the JSON
        int keyIndex = json.indexOf("\"" + key + "\"");
        if (keyIndex == -1) return "";
        
        // Find the colon after the key
        int colonIndex = json.indexOf(":", keyIndex);
        if (colonIndex == -1) return "";
        
        
        int startQuote = json.indexOf("\"", colonIndex);
        if (startQuote == -1) return "";
        
       
        int endQuote = json.indexOf("\"", startQuote + 1);
        if (endQuote == -1) return "";
        
        
        return json.substring(startQuote + 1, endQuote);
    }

   
    static String generateHash(String message) {
        int hash = 0;
        for (int i = 0; i < message.length(); i++) {
            hash = hash + (int) message.charAt(i) * (i + 1);
        }
        return "HASH" + Math.abs(hash);
    }

  
    
    static void showMainMenu() {
        Scanner scanner = new Scanner(System.in);
        int choice = 0;
        
        while (choice != 5) {
            System.out.println("========================================");
            System.out.println("       MESSAGE MANAGEMENT SYSTEM");
            System.out.println("========================================");
            System.out.println("1. View Sent Messages");
            System.out.println("2. View Disregarded Messages");
            System.out.println("3. View All Arrays Summary");
            System.out.println("4. Stored Messages Menu");
            System.out.println("5. Exit");
           
            System.out.print("Enter your choice: ");
            
            choice = scanner.nextInt();
            scanner.nextLine(); // Clear the buffer
            
            switch (choice) {
                case 1:
                    viewSentMessages();
                    break;
                case 2:
                    viewDisregardedMessages();
                    break;
                case 3:
                    viewAllArrays();
                    break;
                case 4:
                    storedMessagesMenu(scanner);
                    break;
                case 5:
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
        scanner.close();
    }

    
    
    static void viewSentMessages() {
        System.out.println(" SENT MESSAGES");
        if (sentMessages.isEmpty()) {
            System.out.println("No sent messages.");
        } else {
            for (int i = 0; i < sentMessages.size(); i++) {
                System.out.println((i + 1) + ". " + sentMessages.get(i));
            }
        }
        System.out.println();
    }

  
    
    static void viewDisregardedMessages() {
        System.out.println(" DISREGARDED MESSAGES");
        if (disregardedMessages.isEmpty()) {
            System.out.println("No disregarded messages.");
        } else {
            for (int i = 0; i < disregardedMessages.size(); i++) {
                System.out.println((i + 1) + ". " + disregardedMessages.get(i));
            }
        }
        System.out.println();
    }

    
    
    static void viewAllArrays() {
        System.out.println("\n--- ALL ARRAYS SUMMARY ---");
        
        System.out.println("\nSent Messages Array:");
        for (String msg : sentMessages) {
            System.out.println("  - " + msg);
        }
        
        System.out.println("\nDisregarded Messages Array:");
        for (String msg : disregardedMessages) {
            System.out.println("  - " + msg);
        }
        
        System.out.println("\nStored Messages Array:");
        for (String msg : storedMessages) {
            System.out.println("  - " + msg);
        }
        
        System.out.println("\nMessage Hashes Array:");
        for (String hash : messageHashes) {
            System.out.println("  - " + hash);
        }
        
        System.out.println("\nMessage IDs Array:");
        for (String id : messageIds) {
            System.out.println("  - " + id);
        }
        System.out.println();
    }

    
    
    static void storedMessagesMenu(Scanner scanner) {
        int choice = 0;
        
        while (choice != 7) {
            
            System.out.println( "STORED MESSAGES MENU");
            System.out.println("a. Display sender and recipient of all stored messages");
            System.out.println("b. Display the longest stored message");
            System.out.println("c. Search for a message ID");
            System.out.println("d. Search messages for a recipient");
            System.out.println("e. Delete a message using hash");
            System.out.println("f. Display full report");
            System.out.println("7. Back to Main Menu");
            System.out.println("========================================");
            System.out.print("Enter your choice (a-f or 7): ");
            
            String input = scanner.nextLine().toLowerCase();
            
            switch (input) {
                case "a":
                    displayAllStoredRecipients();
                    break;
                case "b":
                    displayLongestMessage();
                    break;
                case "c":
                    searchByMessageId(scanner);
                    break;
                case "d":
                    searchByRecipient(scanner);
                    break;
                case "e":
                    deleteByHash(scanner);
                    break;
                case "f":
                    displayReport();
                    break;
                case "7":
                    choice = 7;
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

   
    
    static void displayAllStoredRecipients() {
        System.out.println("\n--- ALL STORED MESSAGES ---");
        if (storedMessages.isEmpty()) {
            System.out.println("No stored messages.");
            return;
        }
        
        for (int i = 0; i < storedMessages.size(); i++) {
            System.out.println("Message " + (i + 1) + ":");
            System.out.println("  Recipient: " + storedRecipients.get(i));
            System.out.println("  Message: " + storedMessages.get(i));
            System.out.println();
        }
    }

    
    
    static void displayLongestMessage() {
        System.out.println("\n--- LONGEST STORED MESSAGE ---");
        if (storedMessages.isEmpty()) {
            System.out.println("No stored messages.");
            return;
        }
        
        String longest = "";
        int longestIndex = 0;
        
        for (int i = 0; i < storedMessages.size(); i++) {
            if (storedMessages.get(i).length() > longest.length()) {
                longest = storedMessages.get(i);
                longestIndex = i;
            }
        }
        
        System.out.println("Longest message: \"" + longest + "\"");
        System.out.println("Length: " + longest.length() + " characters");
        System.out.println("Recipient: " + storedRecipients.get(longestIndex));
    }

    
    
    static void searchByMessageId(Scanner scanner) {
        System.out.print("\nEnter Message ID to search: ");
        String searchId = scanner.nextLine();
        
        boolean found = false;
        
        for (int i = 0; i < messageIds.size(); i++) {
            if (messageIds.get(i).equals(searchId)) {
                System.out.println("\n--- MESSAGE FOUND ---");
                System.out.println("Message ID: " + messageIds.get(i));
                System.out.println("Recipient: " + storedRecipients.get(i));
                System.out.println("Message: \"" + storedMessages.get(i) + "\"");
                found = true;
            }
        }
        
        if (!found) {
            System.out.println("No message found with ID: " + searchId);
        }
    }

   
    
    static void searchByRecipient(Scanner scanner) {
        System.out.print("\nEnter recipient number to search: ");
        String searchRecipient = scanner.nextLine();
        
        System.out.println("\n--- MESSAGES FOR " + searchRecipient + " ---");
        boolean found = false;
        
        // Search in stored messages
        for (int i = 0; i < storedRecipients.size(); i++) {
            if (storedRecipients.get(i).equals(searchRecipient)) {
                System.out.println("(Stored) " + storedMessages.get(i));
                found = true;
            }
        }
        
        if (!found) {
            System.out.println("No messages found for: " + searchRecipient);
        }
    }

   
    
    static void deleteByHash(Scanner scanner) {
        // Show available hashes first
        System.out.println("\n--- AVAILABLE HASHES ---");
        for (int i = 0; i < messageHashes.size(); i++) {
            System.out.println(messageHashes.get(i) + " -> \"" + storedMessages.get(i) + "\"");
        }
        
        System.out.print("\nEnter hash to delete: ");
        String searchHash = scanner.nextLine();
        
        for (int i = 0; i < messageHashes.size(); i++) {
            if (messageHashes.get(i).equals(searchHash)) {
                String deletedMessage = storedMessages.get(i);
                
                // Remove from all parallel arrays
                storedMessages.remove(i);
                storedRecipients.remove(i);
                messageHashes.remove(i);
                messageIds.remove(i);
                
                System.out.println("\nMessage: \"" + deletedMessage + "\" successfully deleted.");
                return;
            }
        }
        
        System.out.println("No message found with hash: " + searchHash);
    }

   
    
    static void displayReport() {
       System.out.println("Stored message report");
        
        if (storedMessages.isEmpty()) {
            System.out.println("No stored messages to display.");
            return;
        }
        
        for (int i = 0; i < storedMessages.size(); i++) {
            System.out.println("----------------------------------------");
            System.out.println("Message Hash: " + messageHashes.get(i));
            System.out.println("Message ID: " + messageIds.get(i));
            System.out.println("Recipient: " + storedRecipients.get(i));
            System.out.println("Message: \"" + storedMessages.get(i) + "\"");
        }
       System.out.println("Total Stored messages:" + storedMessages.size());
    }
}
   

