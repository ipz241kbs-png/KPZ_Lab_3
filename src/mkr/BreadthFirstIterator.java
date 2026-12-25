package mkr;

import task5.LightElementNode;
import task5.LightNode;

import java.util.*;

public class BreadthFirstIterator implements Iterator<LightNode> {
    private final Queue<LightNode> queue = new ArrayDeque<>();

    public BreadthFirstIterator(LightNode root) { queue.add(root); }

    public boolean hasNext() { return !queue.isEmpty(); }

    public LightNode next() {
        LightNode node = queue.remove();
        if (node instanceof LightElementNode element) {
            queue.addAll(element.getChildren());
        }
        return node;
    }
}