package uca.org;

import java.util.*;

public class FamilyTreeCLI {
    private final FamilyTree familyTree;
    private final Scanner scanner;

    public FamilyTreeCLI() {
        this.familyTree = new FamilyTree();
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        System.out.println("Family Tree CLI - Type 'HELP' for commands or 'EXIT' to quit");

        while (true) {
            System.out.print("\n> ");
            String input = scanner.nextLine().trim();

            if (input.equalsIgnoreCase("EXIT")) {
                break;
            } else if (input.equalsIgnoreCase("HELP")) {
                printHelp();
            } else {
                processCommand(input);
            }
        }

        System.out.println("Goodbye!");
    }

    private void processCommand(String input) {
        try {
            String[] parts = input.split("\\s+", 2);
            String command = parts[0].toUpperCase();
            String arguments = parts.length > 1 ? parts[1] : "";

            switch (command) {
                case "ADD_PERSON":
                    handleAddPerson(arguments);
                    break;
                case "ADD_PARENT_CHILD":
                    handleAddParentChild(arguments);
                    break;
                case "MARRY":
                    handleMarry(arguments);
                    break;
                case "ANCESTORS":
                    handleAncestors(arguments);
                    break;
                case "DESCENDANTS":
                    handleDescendants(arguments);
                    break;
                case "SIBLINGS":
                    handleSiblings(arguments);
                    break;
                case "SHOW":
                    handleShow(arguments);
                    break;
                case "LIST":
                    handleList();
                    break;
                default:
                    System.out.println("Unknown command: " + command);
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void handleAddPerson(String arguments) {
        // Parse: "Name" GENDER birthYear [deathYear]
        String[] parts = parseQuotedStrings(arguments);

        if (parts.length < 3) {
            throw new IllegalArgumentException("Invalid format. Use: ADD_PERSON \"Name\" GENDER birthYear [deathYear]");
        }

        String name = parts[0];
        Gender gender = Gender.valueOf(parts[1].toUpperCase());
        int birthYear = Integer.parseInt(parts[2]);

        Person person;
        if (parts.length > 3) {
            Integer deathYear = Integer.parseInt(parts[3]);
            person = familyTree.addPerson(name, gender, birthYear, deathYear);
        } else {
            person = familyTree.addPerson(name, gender, birthYear);
        }

        System.out.println("-> " + person.getId());
    }

    private void handleAddParentChild(String arguments) {
        String[] parts = arguments.split("\\s+");
        if (parts.length != 2) {
            throw new IllegalArgumentException("Invalid format. Use: ADD_PARENT_CHILD parentId childId");
        }

        familyTree.addParentChild(parts[0], parts[1]);
        System.out.println("OK");
    }

    private void handleMarry(String arguments) {
        String[] parts = arguments.split("\\s+");
        if (parts.length != 3) {
            throw new IllegalArgumentException("Invalid format. Use: MARRY personAId personBId year");
        }

        familyTree.marry(parts[0], parts[1], Integer.parseInt(parts[2]));
        System.out.println("OK");
    }

    private void handleAncestors(String arguments) {
        String[] parts = arguments.split("\\s+");
        if (parts.length != 2) {
            throw new IllegalArgumentException("Invalid format. Use: ANCESTORS personId generations");
        }

        String result = familyTree.renderAncestors(parts[0], Integer.parseInt(parts[1]));
        System.out.println(result);
    }

    private void handleDescendants(String arguments) {
        String[] parts = arguments.split("\\s+");
        if (parts.length != 2) {
            throw new IllegalArgumentException("Invalid format. Use: DESCENDANTS personId generations");
        }

        String result = familyTree.renderDescendants(parts[0], Integer.parseInt(parts[1]));
        System.out.println(result);
    }

    private void handleSiblings(String arguments) {
        List<Person> siblings = familyTree.siblingsOf(arguments.trim());
        if (siblings.isEmpty()) {
            System.out.println("<none>");
        } else {
            siblings.forEach(person -> System.out.println("- " + person));
        }
    }

    private void handleShow(String arguments) {
        String result = familyTree.showPerson(arguments.trim());
        System.out.println(result);
    }

    private void handleList() {
        Collection<Person> people = familyTree.getAllPeople();
        if (people.isEmpty()) {
            System.out.println("No people in family tree");
        } else {
            people.forEach(person -> System.out.println("- " + person));
        }
    }

    private String[] parseQuotedStrings(String input) {
        List<String> result = new ArrayList<>();
        boolean inQuote = false;
        StringBuilder current = new StringBuilder();

        for (char c : input.toCharArray()) {
            if (c == '"') {
                inQuote = !inQuote;
                if (!inQuote) {
                    result.add(current.toString());
                    current.setLength(0);
                }
            } else if (c == ' ' && !inQuote) {
                if (current.length() > 0) {
                    result.add(current.toString());
                    current.setLength(0);
                }
            } else {
                current.append(c);
            }
        }

        if (current.length() > 0) {
            result.add(current.toString());
        }

        return result.toArray(new String[0]);
    }

    private void printHelp() {
        System.out.println("Available commands:");
        System.out.println("  ADD_PERSON \"Full Name\" GENDER birthYear [deathYear]");
        System.out.println("  ADD_PARENT_CHILD parentId childId");
        System.out.println("  MARRY personAId personBId year");
        System.out.println("  ANCESTORS personId generations");
        System.out.println("  DESCENDANTS personId generations");
        System.out.println("  SIBLINGS personId");
        System.out.println("  SHOW personId");
        System.out.println("  LIST - Show all people");
        System.out.println("  HELP - Show this help");
        System.out.println("  EXIT - Quit the program");
    }

    public static void main(String[] args) {
        new FamilyTreeCLI().start();
    }
}