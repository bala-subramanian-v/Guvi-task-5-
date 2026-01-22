import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
public class GiftForAstudents {
        public static void main(String[] args) {
            // Using List interface
            List<String> students = new ArrayList<>(Arrays.asList(
                    "Arun", "Bala", "Aishwarya", "Chetan", "Ananya",
                    "David", "Akash", "Priya", "Aarav", "Sneha"
            ));

            System.out.println("All students (" + students.size() + "): " + students);

            // Filter names starting with "A" (case-sensitive)
            List<String> giftReceivers = students.stream()
                    .filter(name -> name.startsWith("A"))
                    // .filter(name -> name.toUpperCase().startsWith("A"))  ← if case-insensitive needed
                    .collect(Collectors.toList());

            System.out.println("\nStudents eligible for special gifts (names start with 'A'):");
            if (giftReceivers.isEmpty()) {
                System.out.println("No students found with name starting with 'A'");
            } else {
                giftReceivers.forEach(name -> System.out.println("→ " + name));
            }

            System.out.println("\nTotal eligible students: " + giftReceivers.size());
        }
}

