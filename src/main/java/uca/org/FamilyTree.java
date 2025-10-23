package uca.org;

import java.util.*;
import java.util.stream.Collectors;
import java.util.*;
import java.util.stream.Collectors;

public class FamilyTree {
    private final Map<String, Person> people;
    private final TraversalStrategy traversalStrategy;
    private final Renderer renderer;

    public FamilyTree() {
        this.people = new HashMap<>();
        this.traversalStrategy = new DFSTraversal();
        this.renderer = new IndentedTreeRenderer();
    }

    public FamilyTree(TraversalStrategy traversalStrategy, Renderer renderer) {
        this.people = new HashMap<>();
        this.traversalStrategy = traversalStrategy;
        this.renderer = renderer;
    }

    public Person addPerson(String fullName, Gender gender, int birthYear) {
        Person person = PersonFactory.createPerson(fullName, gender, birthYear);
        people.put(person.getId(), person);
        return person;
    }

    public Person addPerson(String fullName, Gender gender, int birthYear, Integer deathYear) {
        Person person = PersonFactory.createPerson(fullName, gender, birthYear, deathYear);
        people.put(person.getId(), person);
        return person;
    }

    public void addParentChild(String parentId, String childId) {
        Person parent = getPerson(parentId);
        Person child = getPerson(childId);

        if (hasCycle(parent, child)) {
            throw new IllegalArgumentException("Cycle detected: cannot make " + childId + " a parent of " + parentId);
        }

        if (child.getParents().size() >= 2) {
            throw new IllegalArgumentException("Person " + childId + " already has 2 parents");
        }

        parent.addChild(child);
        child.addParent(parent); // NEW: Add parent reference to child
    }

    public void marry(String personAId, String personBId, int year) {
        Person personA = getPerson(personAId);
        Person personB = getPerson(personBId);

        if (personA.getSpouse() != null) {
            throw new IllegalArgumentException("Person " + personAId + " is already married");
        }
        if (personB.getSpouse() != null) {
            throw new IllegalArgumentException("Person " + personBId + " is already married");
        }

        personA.setSpouse(personB, year);
        personB.setSpouse(personA, year);
    }

    public List<Person> ancestorsOf(String personId, int generations) {
        Person person = getPerson(personId);
        Set<Person> ancestors = new HashSet<>();
        findAncestors(person, ancestors, 0, generations);
        return new ArrayList<>(ancestors);
    }

    // NEW: Recursive method to find ancestors
    private void findAncestors(Person person, Set<Person> ancestors, int currentDepth, int maxDepth) {
        if (currentDepth >= maxDepth) return;

        for (Person parent : person.getParents()) {
            ancestors.add(parent);
            findAncestors(parent, ancestors, currentDepth + 1, maxDepth);
        }
    }

    public List<Person> descendantsOf(String personId, int generations) {
        Person person = getPerson(personId);
        return traversalStrategy.traverse(person, generations);
    }

    public List<Person> siblingsOf(String personId) {
        Person person = getPerson(personId);
        Set<Person> siblings = new HashSet<>();

        // Find siblings through shared parents
        for (Person parent : person.getParents()) {
            for (Person child : parent.getChildren()) {
                if (!child.equals(person)) {
                    siblings.add(child);
                }
            }
        }

        return new ArrayList<>(siblings);
    }

    public List<Person> childrenOf(String personId) {
        Person person = getPerson(personId);
        return person.getChildren();
    }

    public Person spouseOf(String personId) {
        Person person = getPerson(personId);
        return person.getSpouse();
    }

    public String showPerson(String personId) {
        Person person = getPerson(personId);
        StringBuilder sb = new StringBuilder();
        sb.append(person.getId()).append(" | ")
                .append(person.getFullName()).append(" | ")
                .append(person.getGender()).append(" | b.").append(person.getBirthYear());

        if (person.getDeathYear() != null) {
            sb.append(" d.").append(person.getDeathYear());
        }

        if (person.getSpouse() != null) {
            sb.append(" | spouse=").append(person.getSpouse().getId());
        }

        sb.append(" | children=").append(person.getChildren().size());

        return sb.toString();
    }

    // NEW: Proper ancestors rendering
    public String renderAncestors(String personId, int generations) {
        Person person = getPerson(personId);
        StringBuilder result = new StringBuilder();
        renderAncestorsTree(person, result, 0, generations);
        return result.toString();
    }

    private void renderAncestorsTree(Person person, StringBuilder result, int depth, int maxDepth) {
        if (depth > maxDepth) return;

        String indent = "  ".repeat(depth);
        result.append(indent).append("- ").append(person.toString()).append("\n");

        for (Person parent : person.getParents()) {
            renderAncestorsTree(parent, result, depth + 1, maxDepth);
        }
    }

    public String renderDescendants(String personId, int generations) {
        Person person = getPerson(personId);
        return renderer.renderFamilyTree(person, generations);
    }

    private Person getPerson(String personId) {
        Person person = people.get(personId);
        if (person == null) {
            throw new IllegalArgumentException("Person with ID " + personId + " not found");
        }
        return person;
    }

    private boolean hasCycle(Person parent, Person child) {
        // Enhanced cycle detection
        return checkCycle(parent, child, new HashSet<>());
    }

    private boolean checkCycle(Person current, Person target, Set<Person> visited) {
        if (current.equals(target)) return true;
        if (!visited.add(current)) return false;

        for (Person parent : current.getParents()) {
            if (checkCycle(parent, target, visited)) {
                return true;
            }
        }
        return false;
    }

    public Collection<Person> getAllPeople() {
        return people.values();
    }
}