package ticket;

public class MaintenanceTicket extends Ticket {

    private String type;

    public MaintenanceTicket(int id, String title, String desc, String loc, String type) {
        super(id, title, desc, loc);
        this.type = type;
    }

    @Override
    public double priorityScore() {
        return 1.0; // WRONG LOGIC (bad change)
    }
}
