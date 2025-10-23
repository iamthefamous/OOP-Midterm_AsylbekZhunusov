package uca.org;

import java.util.List;

public interface TraversalStrategy {
    List<Person> traverse(Person start, int maxDepth);
}