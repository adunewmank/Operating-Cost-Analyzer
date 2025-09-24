package Project6;

import java.io.*;
import java.util.*;

public class AnalyzeOperatingCosts {
    public static void main(String[] args) {
        // Create a list to store server objects
        List<Server> servers = new ArrayList<>();

        // Create some example servers and add them to the list
        servers.add(new FinancedServer("Gateway", 2024.01, 0.07, 4443.90, 7, 0.04));
        servers.add(new OwnedServer("Compaq", 10.1, 0.05, 3000.00));
        servers.add(new RentalServer("HP", 15.0));

        // Loop through the servers and print their operating costs for 5 years
        for (Server server : servers) {
            // Use printf for consistent formatting with 4 decimal places
            System.out.printf("Operating cost for %s for 5 years: %.4f%n",
                    server.getBrand(),
                    server.getOperatingCost(5));
        }

        // Optionally: Write the results to a file
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("operatingCostsOutput.csv"))) {
            // Add a header row for clarity
            writer.write("Brand,OperatingCost for 5 Years\n");
            for (Server server : servers) {
                // Write output in the same format as expected
                writer.write(String.format("%s,%.4f%n", server.getBrand(), server.getOperatingCost(5)));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
