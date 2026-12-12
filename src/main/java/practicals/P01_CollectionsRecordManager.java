package practicals;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/** Labs 1-3: Student records using ArrayList, HashSet and HashMap. */
public class P01_CollectionsRecordManager {
    static class Student {
        private final int rollNo;
        private String name;
        private double marks;

        Student(int rollNo, String name, double marks) {
            this.rollNo = rollNo;
            this.name = name;
            this.marks = marks;
        }
        int getRollNo() { return rollNo; }
        double getMarks() { return marks; }
        void setName(String name) { this.name = name; }
        void setMarks(double marks) { this.marks = marks; }
        @Override public String toString() {
            return rollNo + " | " + name + " | " + marks;
        }
    }

    public static void main(String[] args) {
        List<Student> students = new ArrayList<>();
        Set<Integer> rollNumbers = new HashSet<>();
        Map<Integer, Student> studentIndex = new HashMap<>();

        addStudent(students, rollNumbers, studentIndex, new Student(101, "Aman", 86));
        addStudent(students, rollNumbers, studentIndex, new Student(102, "Riya", 92));
        addStudent(students, rollNumbers, studentIndex, new Student(103, "Kabir", 78));
        addStudent(students, rollNumbers, studentIndex, new Student(102, "Duplicate", 50));

        System.out.println("STUDENT RECORDS");
        display(students);
        System.out.println("\nSearch roll number 102: " + studentIndex.get(102));

        Student toUpdate = studentIndex.get(101);
        if (toUpdate != null) {
            toUpdate.setName("Aman Sharma");
            toUpdate.setMarks(89);
        }
        Student toDelete = studentIndex.remove(103);
        if (toDelete != null) {
            students.remove(toDelete);
            rollNumbers.remove(103);
        }

        students.sort(Comparator.comparingDouble(Student::getMarks).reversed());
        System.out.println("\nAfter update, delete and sorting by marks (high to low):");
        display(students);
        System.out.println("\nUnique roll numbers: " + rollNumbers);
        System.out.println("HashMap keys: " + studentIndex.keySet());
    }

    private static void addStudent(List<Student> list, Set<Integer> rollNumbers,
                                   Map<Integer, Student> index, Student student) {
        if (rollNumbers.add(student.getRollNo())) {
            list.add(student);
            index.put(student.getRollNo(), student);
        } else {
            System.out.println("Roll number already exists; record skipped: " + student.getRollNo());
        }
    }

    private static void display(List<Student> students) {
        students.forEach(System.out::println);
    }
}
