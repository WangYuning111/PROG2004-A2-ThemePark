// Visitor.java
public class Visitor extends Person {
    private String visitorId;
    private String ticketType;
    private boolean hasPremiumPass;

    // Default constructor
    public Visitor() {
        super();
        this.visitorId = "";
        this.ticketType = "Standard";
        this.hasPremiumPass = false;
    }

    // Parameterized constructor
    public Visitor(String name, int age, String email, String visitorId, String ticketType, boolean hasPremiumPass) {
        super(name, age, email);
        this.visitorId = visitorId;
        this.ticketType = ticketType;
        this.hasPremiumPass = hasPremiumPass;
    }

    // Getters and setters
    public String getVisitorId() {
        return visitorId;
    }

    public void setVisitorId(String visitorId) {
        this.visitorId = visitorId;
    }

    public String getTicketType() {
        return ticketType;
    }

    public void setTicketType(String ticketType) {
        this.ticketType = ticketType;
    }

    public boolean hasPremiumPass() {
        return hasPremiumPass;
    }

    public void setPremiumPass(boolean hasPremiumPass) {
        this.hasPremiumPass = hasPremiumPass;
    }

    @Override
    public String toString() {
        return super.toString() + ", Visitor ID: " + visitorId + ", Ticket Type: " + ticketType + ", Premium Pass: " + hasPremiumPass;
    }
}