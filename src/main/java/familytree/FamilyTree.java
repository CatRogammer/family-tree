package familytree;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.*;

public class FamilyTree {
    private final Map<String, Person> people = new HashMap<>();
    private int nextIdNum = 1;
    private final TraversalStrategy strategy = new RecursionTraversal(); // Polymorphic: could be new FlatTraversal()

    public String addPerson(String fullName, Gender gender, int birthYear, Integer deathYear) {
        String id = "P" + String.format("%03d", nextIdNum++);
        Person.PersonBuilder builder = new Person.PersonBuilder()
                .fullName(fullName)
                .gender(gender)
                .birthYear(birthYear)
                .deathYear(deathYear);
        Person person = builder.build(id);
        people.put(id, person);
        return id;
    }

    public void addParentChild(String parentId, String childId) {
        Person parent = getPerson(parentId);
        Person child = getPerson(childId);
        if (parent == child) {
            throw new IllegalArgumentException("A person cannot be their own parent");
        }
        if (child.getParents().size() >= 2) {
            throw new IllegalArgumentException("Child already has maximum of 2 parents");
        }
        if (isReachable(child, parent)) {
            throw new IllegalArgumentException("Adding this relationship would create a cycle");
        }
        child.addParent(parent);
        parent.addChild(child);
    }

    public void marry(String idA, String idB, int year) {
        Person a = getPerson(idA);
        Person b = getPerson(idB);
        if (a == b) {
            throw new IllegalArgumentException("A person cannot marry themselves");
        }
        if (a.hasActiveMarriage() || b.hasActiveMarriage()) {
            throw new IllegalArgumentException("One or both persons are already in an active marriage");
        }
        Marriage marriageA = new Marriage(b, year);
        Marriage marriageB = new Marriage(a, year);
        a.addMarriage(marriageA);
        b.addMarriage(marriageB);
    }

    private Person getPerson(String id) {
        Person person = people.get(id);
        if (person == null) {
            throw new IllegalArgumentException("Unknown person ID: " + id);
        }
        return person;
    }

    private boolean isReachable(Person start, Person target) {
        Set<Person> visited = new HashSet<>();
        Queue<Person> queue = new LinkedList<>();
        queue.add(start);
        visited.add(start);
        while (!queue.isEmpty()) {
            Person current = queue.poll();
            if (current == target) {
                return true;
            }
            for (Person child : current.getChildren()) {
                if (!visited.contains(child)) {
                    visited.add(child);
                    queue.add(child);
                }
            }
        }
        return false;
    }

    public void printAncestors(String id, int generations) {
        Person person = getPerson(id);
        strategy.traverseAndPrint(person, generations, true);
    }

    public void printDescendants(String id, int generations) {
        Person person = getPerson(id);
        strategy.traverseAndPrint(person, generations, false);
    }

    public void printSiblings(String id) {
        Person person = getPerson(id);
        Set<Person> siblings = new HashSet<>();
        for (Person parent : person.getParents()) {
            for (Person child : parent.getChildren()) {
                if (child != person) {
                    siblings.add(child);
                }
            }
        }
        if (siblings.isEmpty()) {
            System.out.println("<none>");
        } else {
            for (Person sibling : siblings) {
                System.out.println("- " + sibling.shortInfo());
            }
        }
    }

    public void show(String id) {
        Person person = getPerson(id);
        System.out.println(person.summary());
    }
}
