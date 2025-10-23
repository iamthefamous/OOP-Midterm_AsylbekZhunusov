package uca.org;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public abstract class Person {
    private final String id;
    private String fullName;
    private Gender gender;
    private int birthYear;
    private Integer deathYear;
    private final List<Person> children;
    private final List<Person> parents; // NEW: Track parents
    private Person spouse;
    private Integer marriageYear;
    private Integer divorceYear;

    protected Person(String id, String fullName, Gender gender, int birthYear) {
        this(id, fullName, gender, birthYear, null);
    }

    protected Person(String id, String fullName, Gender gender, int birthYear, Integer deathYear) {
        validateInput(id, fullName, birthYear, deathYear);

        this.id = id;
        this.fullName = fullName;
        this.gender = gender;
        this.birthYear = birthYear;
        this.deathYear = deathYear;
        this.children = new ArrayList<>();
        this.parents = new ArrayList<>(); // Initialize parents list
    }

    private void validateInput(String id, String fullName, int birthYear, Integer deathYear) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("ID cannot be blank");
        }
        if (fullName == null || fullName.trim().isEmpty()) {
            throw new IllegalArgumentException("Full name cannot be blank");
        }
        if (birthYear < 0) {
            throw new IllegalArgumentException("Birth year must be positive");
        }
        if (deathYear != null && deathYear < birthYear) {
            throw new IllegalArgumentException("Death year cannot be before birth year");
        }
    }

    // Getters
    public String getId() { return id; }
    public String getFullName() { return fullName; }
    public Gender getGender() { return gender; }
    public int getBirthYear() { return birthYear; }
    public Integer getDeathYear() { return deathYear; }
    public List<Person> getChildren() { return new ArrayList<>(children); }
    public List<Person> getParents() { return new ArrayList<>(parents); } // NEW: Get parents
    public Person getSpouse() { return spouse; }
    public Integer getMarriageYear() { return marriageYear; }
    public Integer getDivorceYear() { return divorceYear; }

    // Setters with validation
    public void setFullName(String fullName) {
        if (fullName == null || fullName.trim().isEmpty()) {
            throw new IllegalArgumentException("Full name cannot be blank");
        }
        this.fullName = fullName;
    }

    public void setBirthYear(int birthYear) {
        if (deathYear != null && birthYear > deathYear) {
            throw new IllegalArgumentException("Birth year cannot be after death year");
        }
        this.birthYear = birthYear;
    }

    public void setDeathYear(Integer deathYear) {
        if (deathYear != null && deathYear < birthYear) {
            throw new IllegalArgumentException("Death year cannot be before birth year");
        }
        this.deathYear = deathYear;
    }

    // Computed methods
    public boolean isAlive() {
        return deathYear == null;
    }

    public int ageIn(int year) {
        if (year < birthYear) {
            throw new IllegalArgumentException("Year cannot be before birth year");
        }
        return year - birthYear;
    }

    // Relationship methods
    public void addChild(Person child) {
        if (child == null) {
            throw new IllegalArgumentException("Child cannot be null");
        }
        if (children.contains(child)) {
            throw new IllegalArgumentException("Child already exists");
        }
        children.add(child);
    }

    // NEW: Add parent method
    public void addParent(Person parent) {
        if (parent == null) {
            throw new IllegalArgumentException("Parent cannot be null");
        }
        if (parents.contains(parent)) {
            throw new IllegalArgumentException("Parent already exists");
        }
        if (parents.size() >= 2) {
            throw new IllegalArgumentException("Cannot have more than 2 parents");
        }
        parents.add(parent);
    }

    public void setSpouse(Person spouse, Integer marriageYear) {
        if (this.spouse != null && spouse != null) {
            throw new IllegalArgumentException("Person already has a spouse");
        }
        this.spouse = spouse;
        this.marriageYear = marriageYear;
        this.divorceYear = null;
    }

    public void divorce(int divorceYear) {
        if (this.spouse == null) {
            throw new IllegalArgumentException("Person is not married");
        }
        if (divorceYear <= marriageYear) {
            throw new IllegalArgumentException("Divorce year must be after marriage year");
        }
        this.divorceYear = divorceYear;
        this.spouse = null;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Person person = (Person) o;
        return Objects.equals(id, person.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return String.format("%s %s (%s, b.%d%s)",
                id, fullName, gender, birthYear,
                deathYear != null ? " d." + deathYear : "");
    }

    // Composite pattern: Person acts as a component
    public abstract void accept(PersonVisitor visitor, int depth);
}