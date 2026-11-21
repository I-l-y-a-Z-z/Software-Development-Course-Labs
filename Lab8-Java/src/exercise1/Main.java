package exercise1;

import java.util.Comparator;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Random random = new Random(8);
        QueryList<LPAStudent> students = new QueryList<>();
        String[] names = {"Ann", "Bob", "Carol", "David", "Emma"};
        String[] courses = {"Java", "Python", "C++"};
        for (int i = 0; i < 25; i++) students.add(new LPAStudent(1000 + i,
                names[random.nextInt(names.length)], courses[random.nextInt(courses.length)],
                2023 + random.nextInt(4), random.nextDouble() * 100));
        QueryList<LPAStudent> matches = students.getMatches("percentComplete", "50");
        System.out.println("Students at most 50% complete, by student ID:");
        matches.sort(Comparator.naturalOrder());
        matches.forEach(System.out::println);
        System.out.println("By course, then completion, then ID:");
        matches.sort(Comparator.comparing(LPAStudent::getCourse)
                .thenComparingDouble(LPAStudent::getPercentComplete)
                .thenComparingInt(LPAStudent::getStudentId));
        matches.forEach(System.out::println);
    }
}
