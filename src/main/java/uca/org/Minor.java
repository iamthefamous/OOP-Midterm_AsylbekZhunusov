package uca.org;
public class Minor extends Person {
    public Minor(String id, String fullName, Gender gender, int birthYear) {
        super(id, fullName, gender, birthYear);
    }

    @Override
    public void accept(PersonVisitor visitor, int depth) {
        visitor.visit(this, depth);
    }
}
