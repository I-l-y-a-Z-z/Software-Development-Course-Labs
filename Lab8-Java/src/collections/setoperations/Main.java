package collections.setoperations;

import java.io.IOException;
import java.util.*;

public class Main {
    public static <T> Set<T> getUnion(List<? extends Set<T>> sets) {
        Set<T> result = new HashSet<>();
        sets.forEach(result::addAll);
        return result;
    }
    public static <T> Set<T> getIntersect(Set<T> first, Set<T> second) {
        Set<T> result = new HashSet<>(first); result.retainAll(second); return result;
    }
    public static <T> Set<T> getDifference(Set<T> first, Set<T> second) {
        Set<T> result = new HashSet<>(first); result.removeAll(second); return result;
    }
    private static void print(String title, Set<Task> tasks) {
        System.out.println(title + " (" + tasks.size() + ")");
        new TreeSet<>(tasks).forEach(System.out::println);
    }
    public static void main(String[] args) throws IOException {
        Set<Task> manager = TaskData.getTasks("all");
        Set<Task> ann = TaskData.getTasks("Ann"), bob = TaskData.getTasks("Bob"), carol = TaskData.getTasks("Carol");
        Set<Task> assigned = getUnion(List.of(ann, bob, carol));
        Set<Task> all = getUnion(List.of(manager, assigned));
        print("Full task list", all);
        print("Assigned to at least one employee", assigned);
        print("Still unassigned", getDifference(all, assigned));
        print("Assigned to multiple employees", getUnion(List.of(
                getIntersect(ann, bob), getIntersect(ann, carol), getIntersect(bob, carol))));
    }
}
