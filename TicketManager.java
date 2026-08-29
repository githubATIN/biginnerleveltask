import java.util.ArrayList;
import java.util.List;

public class TicketManager {
    private final List<Ticket> tickets = new ArrayList<>();
    private int nextTicketId = 1001;
    private int nextUserId = 1;

    public Ticket createTicket(User user, String title, String description,
                               Category category, Priority priority) {
        Ticket ticket = new Ticket(
                nextTicketId++,
                user,
                title,
                description,
                category,
                priority
        );

        tickets.add(ticket);
        nextUserId++;
        return ticket;
    }

    public Ticket findById(int id) {
        for (Ticket ticket : tickets) {
            if (ticket.getTicketId() == id) {
                return ticket;
            }
        }
        return null;
    }

    public List<Ticket> search(String keyword) {
        List<Ticket> result = new ArrayList<>();
        String key = keyword.toLowerCase();

        for (Ticket ticket : tickets) {
            if (String.valueOf(ticket.getTicketId()).contains(key)
                    || ticket.getTitle().toLowerCase().contains(key)
                    || ticket.getDescription().toLowerCase().contains(key)
                    || ticket.getCategory().name().toLowerCase().contains(key)
                    || ticket.getPriority().name().toLowerCase().contains(key)
                    || ticket.getStatus().name().toLowerCase().contains(key)
                    || ticket.getUser().getName().toLowerCase().contains(key)
                    || ticket.getUser().getEmail().toLowerCase().contains(key)) {
                result.add(ticket);
            }
        }

        return result;
    }

    public List<Ticket> getTickets() {
        return tickets;
    }

    public int getNextUserId() {
        return nextUserId;
    }
}
