package practicals;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/** Labs 58-60: Generic Box/Repository and CSV-style student file operations. */
public class P20_GenericsAndFileHandling {
    static class Box<T> {
        private T value;
        void store(T value) { this.value = value; }
        T get() { return value; }
    }
    static class Student {
        private final int rollNo;
        private final String name;
        private double marks;
        Student(int rollNo, String name, double marks) {
            this.rollNo = rollNo; this.name = name; this.marks = marks;
        }
        int rollNo() { return rollNo; }
        String name() { return name; }
        double marks() { return marks; }
        void setMarks(double marks) { this.marks = marks; }
        @Override public String toString() { return rollNo + "," + name + "," + marks; }
    }
    static class StudentRepository<T extends Student> {
        private final List<T> records = new ArrayList<>();
        void add(T student) { records.add(student); }
        List<T> getAll() { return records; }
        Optional<T> findByRollNo(int rollNo) {
            return records.stream().filter(student -> student.rollNo() == rollNo).findFirst();
        }
        boolean updateMarks(int rollNo, double marks) {
            Optional<T> match = findByRollNo(rollNo);
            if (match.isEmpty()) return false;
            match.get().setMarks(marks);
            return true;
        }
    }

    public static void main(String[] args) throws IOException {
        Box<String> note = new Box<>();
        note.store("Generics allow a class to work with different data types.");
        System.out.println(note.get());

        Path inputFile = Path.of("students.csv");
        Path outputFile = Path.of("students-updated.csv");
        if (!Files.exists(inputFile)) {
            Files.writeString(inputFile, "101,Aman,86.0\n102,Riya,92.0\n103,Kabir,78.0\n");
        }

        StudentRepository<Student> repository = new StudentRepository<>();
        try (BufferedReader reader = Files.newBufferedReader(inputFile)) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] fields = line.split(",");
                if (fields.length == 3) repository.add(new Student(Integer.parseInt(fields[0].trim()),
                        fields[1].trim(), Double.parseDouble(fields[2].trim())));
            }
        }

        System.out.println("Records read from file:");
        repository.getAll().forEach(System.out::println);
        System.out.println("Search roll 102: " + repository.findByRollNo(102).orElse(null));
        repository.updateMarks(101, 90.0);

        try (BufferedWriter writer = Files.newBufferedWriter(outputFile)) {
            for (Student student : repository.getAll()) {
                writer.write(student.toString());
                writer.newLine();
            }
        }
        System.out.println("Updated records written to: " + outputFile.toAbsolutePath());
    }
}
