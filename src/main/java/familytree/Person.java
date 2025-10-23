package familytree;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.*;
public class Person {
    private final String id;
    private String fullName;
    private Gender gender;
    private int birthYear;
    private Integer deathYear;
    private final List<Marriage> marriages = new ArrayList<>();
    private final Set<Person> parents = new HashSet<>();
    private final List<Person> children = new ArrayList<>();

    public Person(String id, String fullName, Gender gender, int birthYear, Integer deathYear) {
        if (fullName == null || fullName.isBlank()) {
            throw new IllegalArgumentException("Full name cannot be blank");
        }
        if (birthYear < 0) {
            throw new IllegalArgumentException("Invalid birth year");
        }
        if (deathYear != null && deathYear < birthYear) {
            throw new IllegalArgumentException("Death year cannot be before birth year");
        }
        this.id = id;
        this.fullName = fullName;
        this.gender = gender;
        this.birthYear = birthYear;
        this.deathYear = deathYear;
    }

    public String getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public Gender getGender() {
        return gender;
    }

    public int getBirthYear() {
        return birthYear;
    }

    public Integer getDeathYear() {
        return deathYear;
    }

    public List<Person> getChildren() {
        return Collections.unmodifiableList(children);
    }

    public Set<Person> getParents() {
        return Collections.unmodifiableSet(parents);
    }

    public List<Marriage> getMarriages() {
        return Collections.unmodifiableList(marriages);
    }

    public void setFullName(String fullName) {
        if (fullName == null || fullName.isBlank()) {
            throw new IllegalArgumentException("Full name cannot be blank");
        }
        this.fullName = fullName;
    }

    public void setDeathYear(Integer deathYear) {
        if (deathYear != null && deathYear < birthYear) {
            throw new IllegalArgumentException("Death year cannot be before birth year");
        }
        this.deathYear = deathYear;
    }

    void addParent(Person parent) {
        if (parents.size() >= 2) {
            throw new IllegalArgumentException("Cannot add more than 2 parents");
        }
        parents.add(parent);
    }

    void addChild(Person child) {
        children.add(child);
    }

    void addMarriage(Marriage marriage) {
        marriages.add(marriage);
    }

    public boolean hasActiveMarriage() {
        return marriages.stream().anyMatch(m -> m.getDivorceYear() == null);
    }

    public Person getCurrentSpouse() {
        return marriages.stream()
                .filter(m -> m.getDivorceYear() == null)
                .findFirst()
                .map(Marriage::getSpouse)
                .orElse(null);
    }

    public boolean isAlive() {
        return deathYear == null;
    }

    public int ageIn(int year) {
        if (year < birthYear) {
            return 0; // Or throw exception if preferred
        }
        if (deathYear != null && year > deathYear) {
            return deathYear - birthYear;
        }
        return year - birthYear;
    }

    public String summary() {
        String spouseStr = getCurrentSpouse() != null ? "spouse=" + getCurrentSpouse().getId() : "";
        String deathStr = deathYear != null ? " d." + deathYear : "";
        return id + " | " + fullName + " | " + gender + " | b." + birthYear + deathStr + " | " + spouseStr + " | children=" + children.size();
    }

    public String shortInfo() {
        String deathStr = deathYear != null ? " d." + deathYear : "";
        return id + " " + fullName + " (b." + birthYear + deathStr + ")";
    }

    public static class PersonBuilder {
        private String fullName;
        private Gender gender;
        private int birthYear;
        private Integer deathYear;

        public PersonBuilder fullName(String fullName) {
            this.fullName = fullName;
            return this;
        }

        public PersonBuilder gender(Gender gender) {
            this.gender = gender;
            return this;
        }

        public PersonBuilder birthYear(int birthYear) {
            this.birthYear = birthYear;
            return this;
        }

        public PersonBuilder deathYear(Integer deathYear) {
            this.deathYear = deathYear;
            return this;
        }

        public Person build(String id) {
            return new Person(id, fullName, gender, birthYear, deathYear);
        }
    }
}
