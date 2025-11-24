package task1_;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    private static ArrayList<Message> messages = new ArrayList<>();

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            printMenu();
            while (!sc.hasNextInt()) sc.next();  // הגנה מקלט לא מספרי
            choice = sc.nextInt();
            sc.nextLine(); // ניקוי \n

            switch (choice) {
                case 1:
                    addMessage(sc);
                    break;
                case 2:
                    deleteMessage(sc);
                    break;
                case 3:
                    printAll();
                    break;
                case 4:
                    searchWords(sc);
                    break;
                case 5:
                    printDigital();
                    break;
                case 6:
                    printPreviews();
                    break;
                case 0:
                    System.out.println("Bye!");
                    break;
                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 0);

        sc.close();
    }

    private static void printMenu() {
        System.out.println("\n=== MENU ===");
        System.out.println("1. Add message");
        System.out.println("2. Delete message");
        System.out.println("3. Print all messages");
        System.out.println("4. Count messages containing words");
        System.out.println("5. Print digital messages only");
        System.out.println("6. Print previews of all messages");
        System.out.println("0. Exit");
        System.out.print("Choose: ");
    }

    // 1) הוספת הודעה
    private static void addMessage(Scanner sc) {
        try {
            System.out.print("Type (1 Board, 2 Email, 3 Chat): ");
            int type = sc.nextInt();
            sc.nextLine();

            System.out.print("Sender: ");
            String sender = sc.nextLine();

            System.out.print("Content: ");
            String content = sc.nextLine();

            System.out.print("Importance (1-5): ");
            int imp = sc.nextInt();
            sc.nextLine();

            switch (type) {
                case 1:
                    System.out.print("Category: ");
                    String cat = sc.nextLine();
                    System.out.print("Priority (REGULAR/URGENT/HIGH): ");
                    PriorityType p = PriorityType.valueOf(sc.nextLine().toUpperCase());
                    messages.add(new BoardMessage(sender, content, new java.util.Date(), imp, p, cat));
                    break;

                case 2:
                    System.out.print("Subject: ");
                    String subject = sc.nextLine();
                    messages.add(new EmailMessage(sender, content, imp, subject));
                    break;

                case 3:
                    System.out.print("Chat room: ");
                    String room = sc.nextLine();
                    System.out.print("Group chat? (true/false): ");
                    boolean grp = sc.nextBoolean();
                    sc.nextLine();
                    messages.add(new ChatMessage(sender, content, imp, room, grp));
                    break;

                default:
                    System.out.println("Invalid type");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // 2) מחיקת הודעה
    private static void deleteMessage(Scanner sc) {
        if (messages.isEmpty()) {
            System.out.println("No messages to delete.");
            return;
        }

        printAll();
        System.out.print("Index to delete: ");
        int i = sc.nextInt();
        sc.nextLine();

        if (i >= 0 && i < messages.size()) {
            messages.remove(i);
            System.out.println("Deleted.");
        } else {
            System.out.println("Invalid index.");
        }
    }

    // 3) הדפסת כל ההודעות
    private static void printAll() {
        if (messages.isEmpty()) {
            System.out.println("No messages.");
            return;
        }
        for (int i = 0; i < messages.size(); i++) {
            System.out.println(i + ": " + messages.get(i));
        }
    }

    // 4) ספירת הודעות שמכילות מילים
    private static void searchWords(Scanner sc) {
        System.out.print("Words: ");
        String[] arr = sc.nextLine().split("\\s+");
        ArrayList<String> list = new ArrayList<>();
        for (String s : arr) {
            if (!s.trim().isEmpty())
                list.add(s.trim());
        }

        int count = 0;
        for (Message m : messages) {
            if (m.find(list)) count++;
        }

        System.out.println("Found in " + count + " messages.");
    }

    // 5) הדפסת הודעות דיגיטליות בלבד
    private static void printDigital() {
        boolean found = false;
        for (Message m : messages) {
            if (m instanceof IDigital) {
                found = true;
                System.out.println(m);
                System.out.println(((IDigital) m).printCommunicationMethod());
            }
        }
        if (!found) {
            System.out.println("No digital messages.");
        }
    }

    // 6) הדפסת previews
    private static void printPreviews() {
        if (messages.isEmpty()) {
            System.out.println("No messages.");
            return;
        }
        for (Message m : messages) {
            System.out.println(m.generatePreview());
        }
    }
}
