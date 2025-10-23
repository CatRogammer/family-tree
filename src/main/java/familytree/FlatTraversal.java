package familytree;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.*;

public class FlatTraversal extends TraversalStrategy {
    record LevelPair(Person person, int level) {}

    @Override
    public void traverseAndPrint(Person start, int maxGen, boolean isAncestors) {
        Set<Person> collected = collect(start, maxGen, isAncestors);
        for (Person p : collected) {
            System.out.println("- " + p.shortInfo());
        }
    }

    private Set<Person> collect(Person start, int maxGen, boolean isAncestors) {
        Set<Person> result = new LinkedHashSet<>(); // Preserve some order
        Queue<LevelPair> queue = new LinkedList<>();
        Set<Person> visited = new HashSet<>();
        queue.add(new LevelPair(start, 0));
        visited.add(start);
        result.add(start);
        while (!queue.isEmpty()) {
            LevelPair current = queue.poll();
            if (current.level() >= maxGen) continue;
            List<Person> next = isAncestors ? new ArrayList<>(current.person().getParents()) : current.person().getChildren();
            for (Person n : next) {
                if (visited.add(n)) {
                    queue.add(new LevelPair(n, current.level() + 1));
                    result.add(n);
                }
            }
        }
        return result;
    }
}
