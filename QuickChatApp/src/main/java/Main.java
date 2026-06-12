/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.util.Scanner;
import java.util.Random;
/**
 *
 * @author Thumedi
 */
public class Main {
public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random rand = new Random();
        
        // Task condition requirement simulation
        boolean loggedIn = true; 
        
        if (!loggedIn) {
            System.out.println("Access Denied. Please log in successfully first.");
            return;
        }
        
        System.out.println("Welcome to QuickChat.");
        
        // Loop constraint checks for message storage arrays allocation boundaries
        int maxMessages = 0;
        while (maxMessages <= 0) {
            System.out.print("How many messages do you wish to enter when the application starts? ");
            if (input.hasNextInt()) {
                maxMessages = input.nextInt();
                if (maxMessages <= 0) {
                    System.out.println("Please enter a number greater than 0.");
                }
            } else {
                System.out.println("Invalid entry. Please type an integer number.");
                input.next(); 
            }
        }
        input.nextLine(); // Clear the scanner buffer entry trap
        
        Message[] messageArchive = new Message[maxMessages];
        int totalMessagesProcessed = 0;
        int menuChoice = 0;
        
        // App continues running until user hits option 3 to exit
        while (menuChoice != 3) {
            System.out.println("\n--- MAIN MENU ---");
            System.out.println("Option 1) Send Messages");
            System.out.println("Option 2) Show recently sent messages");
            System.out.println("Option 3) Quit");
            System.out.print("Select an option: ");
            
            if (!input.hasNextInt()) {
                System.out.println("Please select a valid numeric choice.");
                input.nextLine(); 
                continue;
            }
            
            menuChoice = input.nextInt();
            input.nextLine(); // Clear scanner buffer track
            
            if (menuChoice == 1) {
                if (totalMessagesProcessed >= maxMessages) {
                    System.out.println("System Alert: Maximized your pre-set allocation limit of " + maxMessages + " messages.");
                    continue;
                }
                
                while (totalMessagesProcessed < maxMessages) {
                    System.out.println("\n--- Creating Message (" + (totalMessagesProcessed + 1) + " of " + maxMessages + ") ---");
                    
                    // Auto-generate random 10 digit tracker ID number sequence
                    long randomIdNum = 1000000000L + (long)(rand.nextDouble() * 9000000000L);
                    String genID = String.valueOf(randomIdNum).substring(0, 10);
                    
                    // Capture Recipient Cell Number
                    String cell = "";
                    while (true) {
                        System.out.print("Enter Recipient Cell Number: ");
                        cell = input.nextLine().trim();
                        
                        Message temp = new Message(genID, cell, "DUMMY", totalMessagesProcessed);
                        String validation = temp.checkRecipientCell();
                        System.out.println(validation);
                        
                        if (validation.contains("successfully captured")) {
                            break;
                        }
                    }
                    
                    // Capture Character Body Limit Text String 
                    String body = "";
                    while (true) {
                        System.out.print("Enter Message (Max 250 characters): ");
                        body = input.nextLine().trim();
                        
                        if (body.length() > 250) {
                            int overBy = body.length() - 250;
                            System.out.println("Message exceeds 250 characters by " + overBy + "; please reduce the size.");
                        } else {
                            System.out.println("Message ready to send.");
                            break;
                        }
                    }
                    
                    // Selection handling options actions
                    System.out.println("Action Options: 1) Send Message  2) Disregard Message  3) Store Message");
                    System.out.print("Select choice: ");
                    int actionChoice = input.nextInt();
                    input.nextLine(); // Clear buffer
                    
                    Message newMsg = new Message(genID, cell, body, totalMessagesProcessed);
                    System.out.println(newMsg.SentMessage(actionChoice));
                    
                    if (actionChoice == 1 || actionChoice == 3) {
                        System.out.println(newMsg.printMessages());
                        messageArchive[totalMessagesProcessed] = newMsg;
                        totalMessagesProcessed++;
                    } else {
                        System.out.println("Message processing session discarded.");
                    }
                    
                    // Ask cleanly to proceed safely or exit step break back to primary loop context dashboard
                    if (totalMessagesProcessed < maxMessages) {
                        System.out.print("Continue entering remaining messages sequence? (y/n): ");
                        String goOn = input.nextLine().trim();
                        if (goOn.equalsIgnoreCase("n")) {
                            break;
                        }
                    }
                }
                
                System.out.println("\n>>> Total number of active valid messages captured: " + totalMessagesProcessed + " <<<");
                
            } else if (menuChoice == 2) {
                System.out.println("Coming Soon.");
            } else if (menuChoice == 3) {
                System.out.println("Exiting application. Goodbye!");
            } else {
                System.out.println("Invalid choice. Please select 1, 2, or 3.");
            }
        }
        input.close();
    }
}
    

