package uca.org;

public class PersonFactory {
    private static int personCounter = 1;

    private PersonFactory() {}

    public static Person createPerson(String fullName, Gender gender, int birthYear) {
        String id = generateId();
        if (birthYear > java.time.Year.now().getValue() - 18) {
            return new Minor(id, fullName, gender, birthYear);
        } else {
            return new Adult(id, fullName, gender, birthYear);
        }
    }

    public static Person createPerson(String fullName, Gender gender, int birthYear, Integer deathYear) {
        String id = generateId();
        if (birthYear > java.time.Year.now().getValue() - 18) {
            return new Minor(id, fullName, gender, birthYear);
        } else {
            return new Adult(id, fullName, gender, birthYear, deathYear);
        }
    }

    private static String generateId() {
        return String.format("P%03d", personCounter++);
    }
}