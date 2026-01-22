import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class AgeCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        System.out.print("Enter your birthdate (yyyy-MM-dd): ");
        String input = scanner.nextLine().trim();

        try {
            LocalDate birthDate = LocalDate.parse(input, formatter);
            LocalDate today = LocalDate.now();

            // Important: make sure birth date is not in future
            if (birthDate.isAfter(today)) {
                System.out.println("Error: Birth date cannot be in the future!");
                return;
            }

            Period age = Period.between(birthDate, today);

            int years = age.getYears();
            int months = age.getMonths();
            int days = age.getDays();

            System.out.println("\nYour age is " + years + " years, "
                    + months + " months, and " + days + " days.");

            // Optional: formatted nice message
            System.out.printf("Born on %s → Age: %d years, %d months, %d days old today.\n",
                    birthDate, years, months, days);

        } catch (DateTimeParseException e) {
            System.out.println("Invalid date format! Please use yyyy-MM-dd (e.g., 1990-05-15)");
        } catch (Exception e) {
            System.out.println("An error occurred: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}