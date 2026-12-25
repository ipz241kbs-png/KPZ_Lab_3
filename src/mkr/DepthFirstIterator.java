package mkr;

import task5.LightElementNode;
import task5.LightNode;

import java.util.*;

public class DepthFirstIterator implements Iterator<LightNode> {
    private final Deque<LightNode> stack = new ArrayDeque<>();

    public DepthFirstIterator(LightNode root) { stack.push(root); }

    public boolean hasNext() { return !stack.isEmpty(); }

    public LightNode next() {
        if (!hasNext()) throw new NoSuchElementException();
        LightNode node = stack.pop();
        if (node instanceof LightElementNode element) {
            List<LightNode> children = element.getChildren();
            for (int i = children.size() - 1; i >= 0; i--) {
                stack.push(children.get(i));
            }
        }
        return node;
    }
}