public class DiningTable {
    private final int number;
    private final int capacity;

    public DiningTable(int number, int capacity) {
        if (number <= 0) {
            throw new IllegalArgumentException("Table number must be positive.");
        }
        if (capacity <= 0 || capacity > 20) {
            throw new IllegalArgumentException("Table capacity must be between 1 and 20.");
        }
        this.number = number;
        this.capacity = capacity;
    }

    public int getNumber() {
        return number;
    }

    public int getCapacity() {
        return capacity;
    }

    @Override
    public String toString() {
        return "Table " + number + " | Capacity: " + capacity;
    }
}
