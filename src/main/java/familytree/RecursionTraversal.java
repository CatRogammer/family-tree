package familytree;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.*;
public class RecursionTraversal extends TraversalStrategy {
    @Override
    public void traverseAndPrint(Person start, int maxGen, boolean isAncestors) {
        printRec(start, maxGen, 0, isAncestors);
    }

    private void printRec(Person p, int remaining, int level, boolean isAncestors) {
        if (remaining < 0) return;
        System.out.println("  ".repeat(level) + "- " + p.shortInfo());
        if (remaining == 0) return;
        List<Person> next = isAncestors ? new ArrayList<>(p.getParents()) : p.getChildren();
        for (Person n : next) {
            printRec(n, remaining - 1, level + 1, isAncestors);
        }
    }
}
