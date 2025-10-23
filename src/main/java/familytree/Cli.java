package familytree;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Cli {
    private final FamilyTree tree = new FamilyTree();

    public void run() {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.print("> ");
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) continue;
            if (line.equalsIgnoreCase("EXIT")) break;
            try {
                processCommand(line);
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Unexpected error: " + e.getMessage());
            }
        }
        scanner.close();
    }

    private void processCommand(String line) {
        if (line.startsWith("ADD_PERSON")) {
            Pattern pattern = Pattern.compile("ADD_PERSON \"(.*?)\" (MALE|FEMALE|OTHER) (\\d+)( (\\d+))?");
            Matcher matcher = pattern.matcher(line);
            if (matcher.find()) {
                String fullName = matcher.group(1);
                Gender gender = Gender.valueOf(matcher.group(2));
                int birthYear = Integer.parseInt(matcher.group(3));
                Integer deathYear = matcher.group(5) != null ? Integer.parseInt(matcher.group(5)) : null;
                String id = tree.addPerson(fullName, gender, birthYear, deathYear);
                System.out.println(id);
            } else {
                throw new IllegalArgumentException("Invalid ADD_PERSON command format");
            }
        } else if (line.startsWith("ADD_PARENT_CHILD")) {
            Pattern pattern = Pattern.compile("ADD_PARENT_CHILD (P\\d{3}) (P\\d{3})");
            Matcher matcher = pattern.matcher(line);
            if (matcher.find()) {
                tree.addParentChild(matcher.group(1), matcher.group(2));
                System.out.println("OK");
            } else {
                throw new IllegalArgumentException("Invalid ADD_PARENT_CHILD command format");
            }
        } else if (line.startsWith("MARRY")) {
            Pattern pattern = Pattern.compile("MARRY (P\\d{3}) (P\\d{3}) (\\d+)");
            Matcher matcher = pattern.matcher(line);
            if (matcher.find()) {
                tree.marry(matcher.group(1), matcher.group(2), Integer.parseInt(matcher.group(3)));
                System.out.println("OK");
            } else {
                throw new IllegalArgumentException("Invalid MARRY command format");
            }
        } else if (line.startsWith("ANCESTORS")) {
            Pattern pattern = Pattern.compile("ANCESTORS (P\\d{3}) (\\d+)");
            Matcher matcher = pattern.matcher(line);
            if (matcher.find()) {
                tree.printAncestors(matcher.group(1), Integer.parseInt(matcher.group(2)));
            } else {
                throw new IllegalArgumentException("Invalid ANCESTORS command format");
            }
        } else if (line.startsWith("DESCENDANTS")) {
            Pattern pattern = Pattern.compile("DESCENDANTS (P\\d{3}) (\\d+)");
            Matcher matcher = pattern.matcher(line);
            if (matcher.find()) {
                tree.printDescendants(matcher.group(1), Integer.parseInt(matcher.group(2)));
            } else {
                throw new IllegalArgumentException("Invalid DESCENDANTS command format");
            }
        } else if (line.startsWith("SIBLINGS")) {
            Pattern pattern = Pattern.compile("SIBLINGS (P\\d{3})");
            Matcher matcher = pattern.matcher(line);
            if (matcher.find()) {
                tree.printSiblings(matcher.group(1));
            } else {
                throw new IllegalArgumentException("Invalid SIBLINGS command format");
            }
        } else if (line.startsWith("SHOW")) {
            Pattern pattern = Pattern.compile("SHOW (P\\d{3})");
            Matcher matcher = pattern.matcher(line);
            if (matcher.find()) {
                tree.show(matcher.group(1));
            } else {
                throw new IllegalArgumentException("Invalid SHOW command format");
            }
        } else {
            System.out.println("Unknown command");
        }
    }

    public static void main(String[] args) {
        new Cli().run();
    }
}
