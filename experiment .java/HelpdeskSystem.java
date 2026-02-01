import java.util.Scanner;
import java.util.Stack;

class Ticket {
    String studentName;
    String issue;

    Ticket(String studentName, String issue) {
        this.studentName = studentName;
        this.issue = issue;
    }

    public String toString() {
        return "Student: " + studentName + " | Issue: " + issue;
    }
}

public class HelpdeskSystem {
    public static void main(String[] args) {

        Stack<Ticket> ticketStack = new Stack<>();
        Scanner sc = new Scanner(System.in);

        int choice = 0;

        while (choice != 3) {
            System.out.println("\nUNIVERSITY HELPDESK TICKET SYSTEM");
            System.out.println("1. Submit Ticket");
            System.out.println("2. Process Latest Ticket");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();
            sc.nextLine(); // clear newline

            switch (choice) {

                case 1:
                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Issue (ID card / Exam form / Fee etc): ");
                    String issue = sc.nextLine();

                    Ticket t = new Ticket(name, issue);
                    ticketStack.push(t);

                    System.out.println("Ticket submitted successfully!");
                    break;

                case 2:
                    if (ticketStack.isEmpty()) {
                        System.out.println("No tickets to process!");
                    } else {
                        Ticket processed = ticketStack.pop();
                        System.out.println("Processing Ticket:");
                        System.out.println(processed);
                    }
                    break;

                case 3:
                    System.out.println("Exiting Helpdesk System.");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }

        sc.close();
    }
}






