package practicals;

import java.util.List;

/** Labs 52-55: Demonstrate intermediate and terminal Stream operations. */
public class P18_StreamApi {
    public static void main(String[] args) {
        List<Integer> marks = List.of(45, 70, 85, 70, 92, 58, 85, 33, 100);
        System.out.println("Original marks: " + marks);
        System.out.println("Passed marks (filter):");
        marks.stream().filter(mark -> mark >= 40).forEach(System.out::println);
        System.out.println("\nMarks increased by 5 (map): " + marks.stream().map(mark -> mark + 5).toList());
        System.out.println("Sorted unique marks: " + marks.stream().distinct().sorted().toList());
        System.out.println("Top three marks: " + marks.stream().sorted(java.util.Comparator.reverseOrder()).limit(3).toList());
        System.out.println("After skipping first two: " + marks.stream().skip(2).toList());
        System.out.println("Count: " + marks.stream().count());
        System.out.println("Minimum: " + marks.stream().min(Integer::compareTo).orElseThrow());
        System.out.println("Maximum: " + marks.stream().max(Integer::compareTo).orElseThrow());
        System.out.println("First mark above 90: " + marks.stream().filter(mark -> mark > 90).findFirst().orElse(-1));
        System.out.println("Any mark is 100? " + marks.stream().anyMatch(mark -> mark == 100));
        int total = marks.stream().reduce(0, Integer::sum);
        System.out.println("Total using reduce(): " + total);
    }
}
