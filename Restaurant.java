import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;

public class Restaurant {
    private final String name;
    private final ArrayList<Customer> customers;
    private final ArrayList<DiningTable> tables;
    private final ArrayList<Reservation> reservations;
    private int nextCustomerId;
    private int nextReservationId;

    public Restaurant(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Restaurant name cannot be empty.");
        }
        this.name = name.trim();
        customers = new ArrayList<>();
        tables = new ArrayList<>();
        reservations = new ArrayList<>();
        nextCustomerId = 1;
        nextReservationId = 1;
    }

    public String getName() {
        return name;
    }

    public Customer addCustomer(String name, String phone) {
        Customer customer = new Customer(nextCustomerId, name, phone);
        customers.add(customer);
        nextCustomerId++;
        return customer;
    }

    public void addTable(int number, int capacity) {
        for (DiningTable table : tables) {
            if (table.getNumber() == number) {
                throw new IllegalArgumentException("That table number already exists.");
            }
        }
        tables.add(new DiningTable(number, capacity));
    }

    public Reservation makeReservation(int customerId, int tableNumber,
                                       LocalDate date, LocalTime time, int partySize) {
        Customer customer = findCustomer(customerId);
        DiningTable table = findTable(tableNumber);

        if (customer == null) {
            throw new IllegalArgumentException("Customer not found.");
        }
        if (table == null) {
            throw new IllegalArgumentException("Table not found.");
        }
        if (partySize > table.getCapacity()) {
            throw new IllegalArgumentException("The selected table is too small.");
        }
        if (!isTableAvailable(table, date, time, null)) {
            throw new IllegalArgumentException("That table is already reserved around this time.");
        }

        Reservation reservation = new Reservation(nextReservationId, customer,
                table, date, time, partySize);
        reservations.add(reservation);
        nextReservationId++;
        return reservation;
    }

    public boolean cancelReservation(int reservationId) {
        Reservation reservation = findReservation(reservationId);
        if (reservation == null || !reservation.isActive()) {
            return false;
        }
        reservation.cancel();
        return true;
    }

    public boolean rescheduleReservation(int reservationId,
                                         LocalDate newDate, LocalTime newTime) {
        Reservation reservation = findReservation(reservationId);
        if (reservation == null || !reservation.isActive()) {
            return false;
        }
        if (!isTableAvailable(reservation.getTable(), newDate, newTime, reservation)) {
            throw new IllegalArgumentException("The table is not available at the new time.");
        }
        reservation.reschedule(newDate, newTime);
        return true;
    }

    public Customer findCustomer(int id) {
        for (Customer customer : customers) {
            if (customer.getId() == id) {
                return customer;
            }
        }
        return null;
    }

    public Reservation findReservation(int id) {
        for (Reservation reservation : reservations) {
            if (reservation.getId() == id) {
                return reservation;
            }
        }
        return null;
    }

    public DiningTable findTable(int number) {
        for (DiningTable table : tables) {
            if (table.getNumber() == number) {
                return table;
            }
        }
        return null;
    }

    private boolean isTableAvailable(DiningTable table, LocalDate date,
                                     LocalTime time, Reservation ignoredReservation) {
        if (date == null || time == null) {
            throw new IllegalArgumentException("Date and time are required.");
        }

        // Each reservation blocks the table for two hours.
        for (Reservation existing : reservations) {
            if (existing == ignoredReservation || !existing.isActive()
                    || existing.getTable().getNumber() != table.getNumber()
                    || !existing.getDate().equals(date)) {
                continue;
            }

            LocalTime existingStart = existing.getTime();
            LocalTime existingEnd = existingStart.plusHours(2);
            LocalTime requestedEnd = time.plusHours(2);

            if (time.isBefore(existingEnd) && requestedEnd.isAfter(existingStart)) {
                return false;
            }
        }
        return true;
    }

    public void printCustomers() {
        if (customers.isEmpty()) {
            System.out.println("No customers registered.");
            return;
        }
        for (Customer customer : customers) {
            System.out.println(customer);
        }
    }

    public void printTables() {
        if (tables.isEmpty()) {
            System.out.println("No tables have been added.");
            return;
        }
        for (DiningTable table : tables) {
            System.out.println(table);
        }
    }

    public void printReservations(boolean activeOnly) {
        boolean found = false;
        for (Reservation reservation : reservations) {
            if (!activeOnly || reservation.isActive()) {
                System.out.println(reservation);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No reservations to display.");
        }
    }
}
