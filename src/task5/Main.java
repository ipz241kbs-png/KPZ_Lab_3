package task5;

public class Main {
    public static void main(String[] args) {
        LightElementNode list = new LightElementNode(
                "ul", DisplayType.BLOCK, ClosingType.PAIRED, "menu", "list");

        list.add(item().add(new LightTextNode("Головна")));
        list.add(item().add(
                new LightElementNode("span", DisplayType.INLINE, ClosingType.PAIRED, "bold")
                        .add(new LightTextNode("Про нас"))));
        list.add(item().add(
                new LightElementNode("img", DisplayType.INLINE, ClosingType.SINGLE, "icon")));

        System.out.println("outerHTML:\n" + list.outerHTML());
        System.out.println("innerHTML:\n" + list.innerHTML());
        System.out.println("Дочірніх елементів: " + list.getChildrenCount());
    }

    private static LightElementNode item() {
        return new LightElementNode("li", DisplayType.BLOCK, ClosingType.PAIRED);
    }
}