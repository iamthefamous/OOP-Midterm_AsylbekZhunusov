package uca.org;
public class IndentedTreeRenderer implements Renderer {
    private final StringBuilder result = new StringBuilder();

    @Override
    public String render(Person person) {
        return person.toString();
    }

    @Override
    public String renderFamilyTree(Person person, int generations) {
        result.setLength(0);
        renderTree(person, 0, generations);
        return result.toString();
    }

    private void renderTree(Person person, int depth, int maxDepth) {
        if (depth > maxDepth) return;

        String indent = "  ".repeat(depth);
        result.append(indent).append("- ").append(render(person)).append("\n");

        for (Person child : person.getChildren()) {
            renderTree(child, depth + 1, maxDepth);
        }
    }
}