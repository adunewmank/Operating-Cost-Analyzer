package Project6;

/**
 * Server.java
 *
 * Abstract class for server characteristics.
 * Defines methods for operating cost calculation and brand management.
 *
 * Your Name
 * Date Created
 * Course Number and Section
 */

public abstract class Server implements Comparable<Server> {
    private String brand;
    private static int compareNumYears = 5;

    // Constructor
    public Server(String brand) {
        this.brand = brand;
    }

    // Getter and setter for brand
    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    // Getter and setter for compareNumYears (static)
    public static int getCompareNumYears() {
        return compareNumYears;
    }

    public static void setCompareNumYears(int years) {
        compareNumYears = years;
    }

    // Abstract method to calculate operating cost
    public abstract double getOperatingCost(int years);

    @Override
    public int compareTo(Server other) {
        return Double.compare(this.getOperatingCost(compareNumYears), other.getOperatingCost(compareNumYears));
    }

    @Override
    public String toString() {
        return brand; // Ensures the brand is correctly displayed.
    }
}
