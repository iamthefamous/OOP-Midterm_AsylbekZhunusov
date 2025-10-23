package uca.org;

public interface PersonVisitor {
    void visit(Person person, int depth);
    void visit(Adult adult, int depth);
    void visit(Minor minor, int depth);
}
