package mkr;

import task5.*;

import java.util.Iterator;

public class IteratorDemo {
    public static void main(String[] args) {
        LightElementNode root = element("div")
                .add(element("h1").add(new LightTextNode("Заголовок")))
                .add(element("p").add(new LightTextNode("Абзац")));

        System.out.println("В глибину:");
        print(new DepthFirstIterator(root));
        System.out.println("\nВ ширину:");
        print(new BreadthFirstIterator(root));
    }

    private static LightElementNode element(String tag) {
        return new LightElementNode(tag, DisplayType.BLOCK, ClosingType.PAIRED);
    }

    private static void print(Iterator<LightNode> iterator) {
        while (iterator.hasNext()) {
            LightNode node = iterator.next();
            System.out.println(node instanceof LightElementNode e
                    ? "<" + e.getTag() + ">" : node.innerHTML());
        }
    }
}