import person.*;
import ticket.*;
import java.util.*;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<Person> persons = new ArrayList<>();
    static ArrayList<Ticket> tickets = new ArrayList<>();

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n1. Add Person");
            System.out.println("2. Create Ticket");
            System.out.println("3. View Tickets");
            System.out.println("4. Update Status");
            System.out.println("5. Exit");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addPerson();
                    break;
                case 2:
                    createTicket();
                    break;
                case 3:
                    viewTickets();
                    break;
                case 4:
                    updateStatus();
                    break;
                case 5:
                    System.exit(0);
            }
        }
    }

    static void addPerson() {
        System.out.println("1. Student  2. Staff");
        int type = sc.nextInt();

        System.out.print("Enter ID: ");
        int id = sc.nextInt();

        System.out.print("Enter Name: ");
        String name = sc.next();

        System.out.print("Enter Email: ");
        String email = sc.next();

        if (type == 1) {
            System.out.print("Enter Program: ");
            String program = sc.next();

            System.out.print("Enter Semester: ");
            int sem = sc.nextInt();

            persons.add(new Student(id, name, email, program, sem));

        } else {
            System.out.print("Enter Department: ");
            String dept = sc.next();

            persons.add(new Staff(id, name, email, dept));
        }
    }

    static void createTicket() {
        System.out.println("1. Maintenance  2. Cleaning");
        int type = sc.nextInt();

        System.out.print("Enter Ticket ID: ");
        int id = sc.nextInt();

        System.out.print("Enter Title: ");
        String title = sc.next();

        System.out.print("Enter Description: ");
        String desc = sc.next();

        System.out.print("Enter Location: ");
        String loc = sc.next();

        if (type == 1) {
            tickets.add(new MaintenanceTicket(id, title, desc, loc, "Desk"));
        } else {
            tickets.add(new CleaningTicket(id, title, desc, loc, "Trash"));
        }
    }

    static void viewTickets() {
        for (Ticket t : tickets) {
            System.out.println("-------------------------");
            System.out.println("Ticket ID: " + t.getTicketId());
            System.out.println("Status: " + t.getStatus());
            System.out.println("Priority: " + t.priorityScore());
        }
    }

    static void updateStatus() {
        System.out.print("Enter Ticket ID: ");
        int id = sc.nextInt();

        for (Ticket t : tickets) {
            if (t.getTicketId() == id) {
                System.out.print("Enter Status (New / Assigned / Resolved): ");
                String status = sc.next();
                t.setStatus(status);
                System.out.println("Status Updated!");
                return;
            }
        }

        System.out.println("Ticket not found!");
    }
}
static void reportTickets() {
    int newCount = 0, assigned = 0, resolved = 0;

    for (Ticket t : tickets) {
        if (t.getStatus().equalsIgnoreCase("New")) newCount++;
        else if (t.getStatus().equalsIgnoreCase("Assigned")) assigned++;
        else if (t.getStatus().equalsIgnoreCase("Resolved")) resolved++;
    }

    System.out.println("New: " + newCount);
    System.out.println("Assigned: " + assigned);
    System.out.println("Resolved: " + resolved);
}