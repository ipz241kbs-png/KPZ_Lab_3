package task6;

import task5.*;

import java.io.IOException;
import java.lang.ref.Reference;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

public class Main {
    public static void main(String[] args) throws IOException {
        List<String> lines = Files.readAllLines(Path.of("book.txt")).stream()
                .map(l -> l.replace("\uFEFF", ""))
                .filter(l -> !l.isBlank())          // порожні рядки пропускаємо
                .toList();

        measure("Без Легковаговика", () -> build(lines, false));
        List<LightNode> tree = measure("З Легковаговиком", () -> build(lines, true));

        System.out.println("Елементів: " + tree.size());
        System.out.println("Спільних типів: " + ElementType.count());
        System.out.println("\nПочаток верстки:");
        tree.stream().limit(15).forEach(n -> System.out.print(n.outerHTML()));
    }

    private static String tagFor(String line, boolean first) {
        if (first) return "h1";
        if (Character.isWhitespace(line.charAt(0))) return "blockquote";
        if (line.length() < 20) return "h2";
        return "p";
    }

    private static List<LightNode> build(List<String> lines, boolean flyweight) {
        List<LightNode> nodes = new ArrayList<>();
        for (int i = 0; i < lines.size(); i++) {
            String tag = tagFor(lines.get(i), i == 0);
            LightNode text = new LightTextNode(new String(lines.get(i)));

            if (flyweight) {
                nodes.add(new FlyElementNode(ElementType.of(tag), text));
            } else {
                // кожен елемент має власні копії назви тега та класів
                nodes.add(new LightElementNode(new String(tag), DisplayType.BLOCK,
                        ClosingType.PAIRED, new String("book")).add(text));
            }
        }
        return nodes;
    }

    private static List<LightNode> measure(String title, Supplier<List<LightNode>> builder) {
        long before = usedMemory();
        List<LightNode> tree = builder.get();
        long after = usedMemory();
        System.out.println(title + ": " + (after - before) / 1024 + " КБ");
        Reference.reachabilityFence(tree);
        return tree;
    }

    private static long usedMemory() {
        for (int i = 0; i < 3; i++) System.gc();
        Runtime r = Runtime.getRuntime();
        return r.totalMemory() - r.freeMemory();
    }
}