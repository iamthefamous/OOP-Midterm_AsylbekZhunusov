package uca.org;
import java.util.ArrayList;
import java.util.List;

public class DFSTraversal implements TraversalStrategy {
    @Override
    public List<Person> traverse(Person start, int maxDepth) {
        List<Person> result = new ArrayList<>();
        traverseDFS(start, result, 0, maxDepth);
        return result;
    }

    private void traverseDFS(Person person, List<Person> result, int currentDepth, int maxDepth) {
        if (currentDepth > maxDepth) return;

        result.add(person);

        for (Person child : person.getChildren()) {
            traverseDFS(child, result, currentDepth + 1, maxDepth);
        }
    }
}
