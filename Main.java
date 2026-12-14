public class Main {
    public static void main(String[] args) {
        Restaurant restaurant = new Restaurant("Bella Tavola");

        // Sample tables so the program can be tested immediately.
        restaurant.addTable(1, 2);
        restaurant.addTable(2, 4);
        restaurant.addTable(3, 4);
        restaurant.addTable(4, 6);
        restaurant.addTable(5, 8);

        RestaurantConsole console = new RestaurantConsole(restaurant);
        console.start();
    }
}
