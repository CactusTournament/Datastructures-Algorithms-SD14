/** 
 * Description: A console application that calculates average temperatures and counts how many days exceed that average.
 * Author: Brandon Maloney & SD14
 * Date: 2026-01-20
 * **/


import java.io.PrintStream;
import java.nio.charset.StandardCharsets; /* For UTF-8 characters, specifically the degree (°) symbol*/
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class AverageTempApp {
    
    public static void main(String[] args) throws Exception {
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));
        calculateTemperatureStats();
    }
    
    public static void calculateTemperatureStats() {
        try (Scanner scanner = new Scanner(System.in)) {
            
            // Get temperature unit
            String unit = "";
            while (true) {
                System.out.print("Enter temperature unit (C for Celsius, F for Fahrenheit): ");
                unit = scanner.nextLine().strip().toUpperCase();
                switch (unit) {
                    case "C", "F" -> {
                    }
                    default -> {
                        System.out.println("Please enter 'C' or 'F'.");
                        continue;
                    }
                }
                break;
            }
            
            // Get number of days from user
            int numDays = 0;
            while (true) {
                try {
                    System.out.print("Enter the number of days: ");
                    numDays = Integer.parseInt(scanner.nextLine());
                    if (numDays <= 0) {
                        System.out.println("Please enter a positive number.");
                        continue;
                    }
                    break;
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input. Please enter a valid integer.");
                }
            }
            
            // Prompt user to enter all temperature values
            List<Double> temperatures = new ArrayList<>();
            System.out.printf("\nEnter the temperature for each of the %d days (in °%s):\n", numDays, unit);
            for (int i = 0; i < numDays; i++) {
                while (true) {
                    try {
                        System.out.printf("Day %d temperature: ", i + 1);
                        double temp = Double.parseDouble(scanner.nextLine());
                        temperatures.add(temp);
                        break;
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid input. Please enter a valid number.");
                    }
                }
            }
            
            // Calculate average and count above average
            double averageTemp = temperatures.stream().mapToDouble(Double::doubleValue).average().orElse(0);
            long aboveAverageCount = temperatures.stream().filter(t -> t > averageTemp).count();
            
            // Display results
            System.out.println("\n" + "=".repeat(50));
            System.out.printf("Temperature values: %s\n", temperatures);
            System.out.printf("Average temperature: %.2f°%s\n", averageTemp, unit);
            System.out.printf("Number of days above average: %d\n", aboveAverageCount);
            System.out.println("=".repeat(50));
            System.out.println("\nThank you for using the Average Temperature Calculator! Goodbye!");
        }
    }
}
