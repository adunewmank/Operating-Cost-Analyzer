package Project6;

/**
 * FinancedServer.java
 *
 * Represents a financed server with loan details.
 *
 * Your Name
 * Date Created
 * Course Number and Section
 */
public class FinancedServer extends OwnedServer {
    private int loanTerm;  // Loan term in years
    private double apr;    // Annual percentage rate (APR)

    // Constructor
    public FinancedServer(String brand, double maintenanceCost, double failureRate, double baseCost, int loanTerm, double apr) {
        super(brand, maintenanceCost, failureRate, baseCost);
        this.loanTerm = loanTerm;
        this.apr = apr;
    }

    // Getters and setters
    public int getLoanTerm() {
        return loanTerm;
    }

    public void setLoanTerm(int loanTerm) {
        this.loanTerm = loanTerm;
    }

    public double getApr() {
        return apr;
    }

    public void setApr(double apr) {
        this.apr = apr;
    }

    /**
     * Calculates the total operating cost of the server over a given number of years.
     *
     * @param years The number of years to calculate costs for.
     * @return The total operating cost.
     */
    @Override
    public double getOperatingCost(int years) {
        double baseCost = getBaseCost();
        double maintenanceCost = getMaintenanceCost();
        double failureRate = getFailureRate();

        // Loan payment calculations using amortization formula
        double monthlyRate = apr / 12.0; // Convert APR to a monthly rate
        int totalMonths = loanTerm * 12;
        double monthlyPayment = (baseCost * monthlyRate) / (1 - Math.pow(1 + monthlyRate, -totalMonths));
        double totalLoanPayment = Math.min(loanTerm, years) * 12 * monthlyPayment; // Total payments up to 'years'

        // Calculate maintenance costs
        double maintenanceCostTotal = (1 + failureRate) * maintenanceCost * years;

        // If the loan term is exceeded, add maintenance beyond loan term
        if (years > loanTerm) {
            maintenanceCostTotal += (1 + failureRate) * maintenanceCost * (years - loanTerm);
        }

        // Total cost is the sum of loan payments and maintenance costs
        return totalLoanPayment + maintenanceCostTotal;
    }

    /**
     * Generates a string representation of the financed server.
     *
     * @return A comma-separated string of the server's attributes.
     */
    @Override
    public String toString() {
        // Use OwnedServer's toString and modify it to include loanTerm and apr
        String baseString = super.toString();

        // Append loanTerm and apr, making sure we keep the "N/A" between the cost and loan information.
        return String.format("%s,N/A,%.2f,%.2f,%d,%.2f", baseString, getBaseCost(), getFailureRate(), loanTerm, apr);
    }}


