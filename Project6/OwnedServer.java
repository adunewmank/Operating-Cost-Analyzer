package Project6;

/**
 * OwnedServer.java
 *
 * Represents an owned server with maintenance and failure rate costs.
 *
 * Your Name
 * Date Created
 * Course Number and Section
 */

public class OwnedServer extends Server {
    private double maintenanceCost;
    private double failureRate;
    private double baseCost;

    // Constructor
    public OwnedServer(String brand, double maintenanceCost, double failureRate, double baseCost) {
        super(brand);
        this.maintenanceCost = maintenanceCost;
        this.failureRate = failureRate;
        this.baseCost = baseCost;
    }

    // Getters and setters
    public double getMaintenanceCost() {
        return maintenanceCost;
    }

    public void setMaintenanceCost(double maintenanceCost) {
        this.maintenanceCost = maintenanceCost;
    }

    public double getFailureRate() {
        return failureRate;
    }

    public void setFailureRate(double failureRate) {
        this.failureRate = failureRate;
    }

    public double getBaseCost() {
        return baseCost;
    }

    public void setBaseCost(double baseCost) {
        this.baseCost = baseCost;
    }

    // Implementing getOperatingCost
    @Override
    public double getOperatingCost(int years) {
        return baseCost + (1 + failureRate) * years * maintenanceCost;
    }

    @Override
    public String toString() {
        // Format all double values to two decimal places
        return String.format("%s,N/A,%.2f,%.2f,%.2f,N/A,N/A",
                getBrand(), maintenanceCost, failureRate, baseCost);
    }
}
