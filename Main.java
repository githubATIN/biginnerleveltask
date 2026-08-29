import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final TicketManager manager = new TicketManager();

    public static void main(String[] args) {
        System.out.println("======================================");
        System.out.println("       STUDENT HELP DESK SYSTEM");
        System.out.println("======================================");

        boolean running = true;

        while (running) {
            printMenu();
            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1 -> createTicket();
                case 2 -> updateTicket();
                case 3 -> resolveTicket();
                case 4 -> viewTicket();
                case 5 -> searchTickets();
                case 6 -> viewAllTickets();
                case 7 -> {
                    running = false;
                    System.out.println("\nThank you for using Student Help Desk!");
                }
                default -> System.out.println("\nInvalid menu choice. Please enter 1-7.");
            }
        }

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n------------- MAIN MENU -------------");
        System.out.println("1. Create Ticket");
        System.out.println("2. Update Ticket");
        System.out.println("3. Resolve/Close Ticket");
        System.out.println("4. View Ticket");
        System.out.println("5. Search Tickets");
        System.out.println("6. View All Tickets");
        System.out.println("7. Exit");
        System.out.println("-------------------------------------");
    }

    private static void createTicket() {
        System.out.println("\n========== CREATE TICKET ==========");

        String studentName = readNonEmpty("Student name: ");
        String email = readEmail("Student email: ");
        String title = readNonEmpty("Ticket title: ");
        String description = readNonEmpty("Description: ");
        Category category = readCategory();
        Priority priority = readPriority();

        User user = new User(manager.getNextUserId(), studentName, email);
        Ticket ticket = manager.createTicket(user, title, description, category, priority);

        System.out.println("\nTicket created successfully!");
        printTicket(ticket);
    }

    private static void updateTicket() {
        System.out.println("\n========== UPDATE TICKET ==========");

        int id = readInt("Enter ticket ID: ");
        Ticket ticket = manager.findById(id);

        if (ticket == null) {
            System.out.println("Ticket not found.");
            return;
        }

        if (ticket.getStatus() == TicketStatus.RESOLVED ||
            ticket.getStatus() == TicketStatus.CLOSED) {
            System.out.println("Resolved/closed tickets cannot be updated.");
            return;
        }

        System.out.println("Press Enter to keep the current value.");

        String title = readOptional("New title [" + ticket.getTitle() + "]: ");
        if (!title.isEmpty()) {
            ticket.setTitle(title);
        }

        String description = readOptional("New description [" + ticket.getDescription() + "]: ");
        if (!description.isEmpty()) {
            ticket.setDescription(description);
        }

        System.out.println("Current category: " + ticket.getCategory());
        String changeCategory = readOptional("Change category? (y/n): ");
        if (changeCategory.equalsIgnoreCase("y")) {
            ticket.setCategory(readCategory());
        }

        System.out.println("Current priority: " + ticket.getPriority());
        String changePriority = readOptional("Change priority? (y/n): ");
        if (changePriority.equalsIgnoreCase("y")) {
            ticket.setPriority(readPriority());
        }

        if (ticket.getStatus() == TicketStatus.OPEN) {
            ticket.setStatus(TicketStatus.IN_PROGRESS);
        }

        System.out.println("\nTicket updated successfully!");
        printTicket(ticket);
    }

    private static void resolveTicket() {
        System.out.println("\n======= RESOLVE/CLOSE TICKET =======");

        int id = readInt("Enter ticket ID: ");
        Ticket ticket = manager.findById(id);

        if (ticket == null) {
            System.out.println("Ticket not found.");
            return;
        }

        if (ticket.getStatus() == TicketStatus.CLOSED) {
            System.out.println("Ticket is already closed.");
            return;
        }

        if (ticket.getStatus() == TicketStatus.RESOLVED) {
            System.out.println("Ticket is already resolved.");
            String close = readOptional("Close this ticket now? (y/n): ");
            if (close.equalsIgnoreCase("y")) {
                ticket.setStatus(TicketStatus.CLOSED);
                System.out.println("Ticket closed successfully.");
            }
            return;
        }

        ticket.setStatus(TicketStatus.RESOLVED);
        System.out.println("Ticket marked as RESOLVED.");

        String close = readOptional("Close this ticket now? (y/n): ");
        if (close.equalsIgnoreCase("y")) {
            ticket.setStatus(TicketStatus.CLOSED);
            System.out.println("Ticket closed successfully.");
        }
    }

    private static void viewTicket() {
        System.out.println("\n========== VIEW TICKET ==========");

        int id = readInt("Enter ticket ID: ");
        Ticket ticket = manager.findById(id);

        if (ticket == null) {
            System.out.println("Ticket not found.");
        } else {
            printTicket(ticket);
        }
    }

    private static void searchTickets() {
        System.out.println("\n========== SEARCH TICKETS ==========");

        String keyword = readNonEmpty("Enter keyword (title/category/status/student): ");
        var results = manager.search(keyword);

        if (results.isEmpty()) {
            System.out.println("No matching tickets found.");
            return;
        }

        System.out.println("\nFound " + results.size() + " ticket(s):");
        for (Ticket ticket : results) {
            printShortTicket(ticket);
        }
    }

    private static void viewAllTickets() {
        System.out.println("\n========== ALL TICKETS ==========");

        if (manager.getTickets().isEmpty()) {
            System.out.println("No tickets available.");
            return;
        }

        for (Ticket ticket : manager.getTickets()) {
            printShortTicket(ticket);
        }
    }

    private static void printTicket(Ticket ticket) {
        System.out.println("\n--------------------------------------");
        System.out.println("Ticket ID    : " + ticket.getTicketId());
        System.out.println("Student      : " + ticket.getUser().getName());
        System.out.println("Email        : " + ticket.getUser().getEmail());
        System.out.println("Title        : " + ticket.getTitle());
        System.out.println("Description  : " + ticket.getDescription());
        System.out.println("Category     : " + ticket.getCategory());
        System.out.println("Priority     : " + ticket.getPriority());
        System.out.println("Status       : " + ticket.getStatus());
        System.out.println("Created At   : " + ticket.getCreatedAt());
        System.out.println("Updated At   : " + ticket.getUpdatedAt());
        System.out.println("--------------------------------------");
    }

    private static void printShortTicket(Ticket ticket) {
        System.out.printf(
            "ID: %d | %-20s | Category: %-10s | Priority: %-6s | Status: %s%n",
            ticket.getTicketId(),
            ticket.getTitle(),
            ticket.getCategory(),
            ticket.getPriority(),
            ticket.getStatus()
        );
    }

    private static int readInt(String message) {
        while (true) {
            System.out.print(message);
            String input = scanner.nextLine().trim();

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Please enter a valid integer.");
            }
        }
    }

    private static String readNonEmpty(String message) {
        while (true) {
            System.out.print(message);
            String input = scanner.nextLine().trim();

            if (!input.isEmpty()) {
                return input;
            }

            System.out.println("Input cannot be empty.");
        }
    }

    private static String readOptional(String message) {
        System.out.print(message);
        return scanner.nextLine().trim();
    }

    private static String readEmail(String message) {
        while (true) {
            String email = readNonEmpty(message);

            if (email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
                return email;
            }

            System.out.println("Invalid email format.");
        }
    }

    private static Category readCategory() {
        while (true) {
            System.out.println("\nSelect category:");
            Category[] categories = Category.values();

            for (int i = 0; i < categories.length; i++) {
                System.out.println((i + 1) + ". " + categories[i]);
            }

            int choice = readInt("Choice: ");

            if (choice >= 1 && choice <= categories.length) {
                return categories[choice - 1];
            }

            System.out.println("Invalid category choice.");
        }
    }

    private static Priority readPriority() {
        while (true) {
            System.out.println("\nSelect priority:");
            Priority[] priorities = Priority.values();

            for (int i = 0; i < priorities.length; i++) {
                System.out.println((i + 1) + ". " + priorities[i]);
            }

            int choice = readInt("Choice: ");

            if (choice >= 1 && choice <= priorities.length) {
                return priorities[choice - 1];
            }

            System.out.println("Invalid priority choice.");
        }
    }
}
