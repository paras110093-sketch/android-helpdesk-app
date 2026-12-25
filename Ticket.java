package com.parasjain.helpdesk;

/** One IT support ticket. */
public class Ticket {
    public long id;
    public String title;
    public String priority;   // High, Medium, Low
    public String status;     // Open, In Progress, Resolved
    public String createdAt;

    public Ticket(long id, String title, String priority, String status, String createdAt) {
        this.id = id;
        this.title = title;
        this.priority = priority;
        this.status = status;
        this.createdAt = createdAt;
    }

    /** Next status when the user taps the status button: Open -> In Progress -> Resolved -> Open. */
    public String nextStatus() {
        switch (status) {
            case "Open": return "In Progress";
            case "In Progress": return "Resolved";
            default: return "Open";
        }
    }
}
