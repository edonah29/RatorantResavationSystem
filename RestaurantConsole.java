import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class RestaurantConsole {
    private final Restaurant restaurant;
    private final Scanner scanner;

    public RestaurantConsole(Restaurant restaurant) {
        if (restaurant == null) {
            throw new IllegalArgumentException("Restaurant is required.");
        }
        this.restaurant = restaurant;
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        boolean running = true;
        while (running) {
            showMenu();
            int choice = readInt("Choose an option: ");
            try {
                switch (choice) {
                    case 1 -> addCustomer();
                    case 2 -> restaurant.printCustomers();
                    case 3 -> restaurant.printTables();
                    case 4 -> makeReservation();
                    case 5 -> restaurant.printReservations(false);
                    case 6 -> cancelReservation();
                    case 7 -> rescheduleReservation();
                    case 8 -> searchReservation();
                    case 9 -> running = false;
                    default -> System.out.println("Please choose a number from 1 to 9.");
                }
            } catch (IllegalArgumentException ex) {
                System.out.println("Error: " + ex.getMessage());
            }
            System.out.println();
        }
        System.out.println("Thank you for using " + restaurant.getName() + "!");
    }

    private void showMenu() {
        System.out.println("======================================");
        System.out.println("     " + restaurant.getName().toUpperCase());
        System.out.println("       RESERVATION SYSTEM");
        System.out.println("======================================");
        System.out.println("1. Add customer");
        System.out.println("2. View customers");
        System.out.println("3. View tables");
        System.out.println("4. Make reservation");
        System.out.println("5. View all reservations");
        System.out.println("6. Cancel reservation");
        System.out.println("7. Change reservation date/time");
        System.out.println("8. Search reservation");
        System.out.println("9. Exit");
    }

    private void addCustomer() {
        String name = readText("Customer name: ");
        String phone = readText("Phone number: ");
        Customer customer = restaurant.addCustomer(name, phone);
        System.out.println("Customer added successfully. ID: " + customer.getId());
    }

    private void makeReservation() {
        int customerId = readInt("Customer ID: ");
        int tableNumber = readInt("Table number: ");
        LocalDate date = readDate("Date (YYYY-MM-DD): ");
        LocalTime time = readTime("Time (HH:MM): ");
        int guests = readInt("Number of guests: ");

        Reservation reservation = restaurant.makeReservation(
                customerId, tableNumber, date, time, guests);
        System.out.println("Reservation created successfully!");
        System.out.println(reservation);
    }

    private void cancelReservation() {
        int id = readInt("Reservation ID to cancel: ");
        if (restaurant.cancelReservation(id)) {
            System.out.println("Reservation cancelled.");
        } else {
            System.out.println("Active reservation not found.");
        }
    }

    private void rescheduleReservation() {
        int id = readInt("Reservation ID: ");
        LocalDate date = readDate("New date (YYYY-MM-DD): ");
        LocalTime time = readTime("New time (HH:MM): ");
        if (restaurant.rescheduleReservation(id, date, time)) {
            System.out.println("Reservation updated.");
        } else {
            System.out.println("Active reservation not found.");
        }
    }

    private void searchReservation() {
        int id = readInt("Reservation ID: ");
        Reservation reservation = restaurant.findReservation(id);
        if (reservation == null) {
            System.out.println("Reservation not found.");
        } else {
            System.out.println(reservation);
        }
    }

    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException ex) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    private String readText(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private LocalDate readDate(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return LocalDate.parse(scanner.nextLine().trim());
            } catch (DateTimeParseException ex) {
                System.out.println("Use the format YYYY-MM-DD.");
            }
        }
    }

    private LocalTime readTime(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return LocalTime.parse(scanner.nextLine().trim());
            } catch (DateTimeParseException ex) {
                System.out.println("Use the format HH:MM.");
            }
        }
    }
}
