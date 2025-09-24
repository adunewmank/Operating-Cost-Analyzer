package Project6;

import java.text.DecimalFormat;

/**
 * RentalServer.java
 *
 * Represents a rental server with annual rent.
 *
 * Your Name
 * Date Created
 * Course Number and Section
 */

public class RentalServer extends Server {
    private double annualRent;

    // Constructor
    public RentalServer(String brand, double annualRent) {
        super(brand);
        this.annualRent = annualRent;
    }

    // Getters and setters
    public double getAnnualRent() {
        return annualRent;
    }

    public void setAnnualRent(double rent) {
        this.annualRent = rent;
    }

    // Implementing getOperatingCost
    @Override
    public double getOperatingCost(int years) {
        return annualRent * years;
    }

    @Override
    public String toString() {
        // Use String.format to ensure 2 decimal places for annualRent
        return String.format("%s,%.2f,N/A,N/A,N/A,N/A,N/A", getBrand(), annualRent);
    }
}
