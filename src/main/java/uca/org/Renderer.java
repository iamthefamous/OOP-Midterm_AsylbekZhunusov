package uca.org;

public interface Renderer {
    String render(Person person);
    String renderFamilyTree(Person person, int generations);
}
