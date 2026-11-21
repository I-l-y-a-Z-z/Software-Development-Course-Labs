package exercise1;

import java.util.Locale;
import java.util.Objects;

public class Student implements QueryItem, Comparable<Student> {
    private final int studentId;
    private final String name;
    private final String course;
    private final int year;

    public Student(int studentId, String name, String course, int year) {
        this.studentId = studentId;
        this.name = Objects.requireNonNull(name);
        this.course = Objects.requireNonNull(course);
        this.year = year;
    }
    public int getStudentId() { return studentId; }
    public String getName() { return name; }
    public String getCourse() { return course; }
    public int getYear() { return year; }
    @Override
    public int compareTo(Student other) { return Integer.compare(studentId, other.studentId); }
    @Override
    public boolean matchFieldValue(String fieldName, String value) {
        return switch (fieldName.toLowerCase(Locale.ROOT)) {
            case "id", "studentid" -> Integer.toString(studentId).equals(value);
            case "name" -> name.equalsIgnoreCase(value);
            case "course" -> course.equalsIgnoreCase(value);
            case "year", "yearstarted" -> Integer.toString(year).equals(value);
            default -> false;
        };
    }
    @Override
    public String toString() { return "%04d %-12s %-10s %d".formatted(studentId, name, course, year); }
}
