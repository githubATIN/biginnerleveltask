import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Ticket {
    private final int ticketId;
    private final User user;
    private String title;
    private String description;
    private Category category;
    private Priority priority;
    private TicketStatus status;
    private final LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

    public Ticket(int ticketId, User user, String title, String description,
                  Category category, Priority priority) {
        this.ticketId = ticketId;
        this.user = user;
        this.title = title;
        this.description = description;
        this.category = category;
        this.priority = priority;
        this.status = TicketStatus.OPEN;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = createdAt;
    }

    public int getTicketId() {
        return ticketId;
    }

    public User getUser() {
        return user;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if (title != null && !title.trim().isEmpty()) {
            this.title = title.trim();
            touch();
        }
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        if (description != null && !description.trim().isEmpty()) {
            this.description = description.trim();
            touch();
        }
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        if (category != null) {
            this.category = category;
            touch();
        }
    }

    public Priority getPriority() {
        return priority;
    }

    public void setPriority(Priority priority) {
        if (priority != null) {
            this.priority = priority;
            touch();
        }
    }

    public TicketStatus getStatus() {
        return status;
    }

    public void setStatus(TicketStatus status) {
        if (status == null) {
            return;
        }

        if (!isValidStatusChange(this.status, status)) {
            System.out.println("Invalid status change: " + this.status + " -> " + status);
            return;
        }

        this.status = status;
        touch();
    }

    private boolean isValidStatusChange(TicketStatus oldStatus, TicketStatus newStatus) {
        if (oldStatus == newStatus) {
            return true;
        }

        switch (oldStatus) {
            case OPEN:
                return newStatus == TicketStatus.IN_PROGRESS ||
                       newStatus == TicketStatus.RESOLVED;
            case IN_PROGRESS:
                return newStatus == TicketStatus.RESOLVED;
            case RESOLVED:
                return newStatus == TicketStatus.CLOSED;
            case CLOSED:
                return false;
            default:
                return false;
        }
    }

    private void touch() {
        updatedAt = LocalDateTime.now();
    }

    public String getCreatedAt() {
        return createdAt.format(FORMATTER);
    }

    public String getUpdatedAt() {
        return updatedAt.format(FORMATTER);
    }
}
