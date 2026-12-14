import java.time.LocalDate;
import java.time.LocalTime;

public class Reservation {
    private final int id;
    private final Customer customer;
    private final DiningTable table;
    private LocalDate date;
    private LocalTime time;
    private final int partySize;
    private boolean active;

    public Reservation(int id, Customer customer, DiningTable table,
                       LocalDate date, LocalTime time, int partySize) {
        if (id <= 0) {
            throw new IllegalArgumentException("Reservation ID must be positive.");
        }
        if (customer == null || table == null) {
            throw new IllegalArgumentException("Customer and table are required.");
        }
        if (date == null || date.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("Reservation date cannot be in the past.");
        }
        if (time == null || time.isBefore(LocalTime.of(10, 0))
                || time.isAfter(LocalTime.of(22, 0))) {
            throw new IllegalArgumentException("Reservations must be between 10:00 and 22:00.");
        }
        if (partySize <= 0 || partySize > table.getCapacity()) {
            throw new IllegalArgumentException("Party size must fit the table.");
        }

        this.id = id;
        this.customer = customer;
        this.table = table;
        this.date = date;
        this.time = time;
        this.partySize = partySize;
        this.active = true;
    }

    public int getId() {
        return id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public DiningTable getTable() {
        return table;
    }

    public LocalDate getDate() {
        return date;
    }

    public LocalTime getTime() {
        return time;
    }

    public int getPartySize() {
        return partySize;
    }

    public boolean isActive() {
        return active;
    }

    public void cancel() {
        active = false;
    }

    public void reschedule(LocalDate newDate, LocalTime newTime) {
        if (newDate == null || newDate.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("Reservation date cannot be in the past.");
        }
        if (newTime == null || newTime.isBefore(LocalTime.of(10, 0))
                || newTime.isAfter(LocalTime.of(22, 0))) {
            throw new IllegalArgumentException("Reservations must be between 10:00 and 22:00.");
        }
        this.date = newDate;
        this.time = newTime;
    }

    @Override
    public String toString() {
        return "Reservation #" + id
                + " | " + customer.getName()
                + " | Table " + table.getNumber()
                + " | " + date + " at " + time
                + " | Guests: " + partySize
                + " | Status: " + (active ? "ACTIVE" : "CANCELLED");
    }
}
