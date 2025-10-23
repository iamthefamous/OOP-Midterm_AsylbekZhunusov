package uca.org;
public class Adult extends Person {
    public Adult(String id, String fullName, Gender gender, int birthYear) {
        super(id, fullName, gender, birthYear);
    }

    public Adult(String id, String fullName, Gender gender, int birthYear, Integer deathYear) {
        super(id, fullName, gender, birthYear, deathYear);
    }

    @Override
    public void accept(PersonVisitor visitor, int depth) {
        visitor.visit(this, depth);
    }
}
