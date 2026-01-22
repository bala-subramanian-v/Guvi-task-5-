import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class NonEmptyString{
    public static void main(String[] args) {
        // Given list
        List<String> listStrings = Arrays.asList("abc", "", "bc", "efg", "abcd", "", "jkl");

        List<String> nonEmpty = listStrings.stream()
                .filter(s -> !s.isEmpty())          // or: s -> s.trim().length() > 0
                .collect(Collectors.toList());

        System.out.println("Original list: " + listStrings);
        System.out.println("Non-empty strings: " + nonEmpty);
        System.out.println("Count of non-empty: " + nonEmpty.size());

        // Alternative: just print them one per line
        System.out.println("\nNon-empty strings (printed one per line):");
        listStrings.stream()
                .filter(s -> !s.isEmpty())
                .forEach(System.out::println);
    }
}