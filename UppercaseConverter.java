import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;
import java.util.stream.Collectors;

public class UppercaseConverter {
    public static void main(String[] args) {
        // Given list
        List<String> names = Stream.of("aBc", "d", "ef").collect(Collectors.toList());
        // or: List<String> names = Arrays.asList("aBc", "d", "ef");

        List<String> upperCaseNames = names.stream()
                .map(String::toUpperCase)           // method reference
                // or: .map(s -> s.toUpperCase())
                .collect(Collectors.toList());

        System.out.println("Original: " + names);
        System.out.println("Uppercase: " + upperCaseNames);
        // Output:
        // Original: [aBc, d, ef]
        // Uppercase: [ABC, D, EF]
    }
}