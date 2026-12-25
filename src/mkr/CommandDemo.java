package mkr;

import task5.*;

public class CommandDemo {
    public static void main(String[] args) {
        LightElementNode div = new LightElementNode(
                "div", DisplayType.BLOCK, ClosingType.PAIRED);
        CommandHistory history = new CommandHistory();
        LightTextNode first = new LightTextNode("Перший ");

        history.execute(new AddNodeCommand(div, first));
        history.execute(new AddNodeCommand(div, new LightTextNode("Другий")));
        System.out.print("Додали: " + div.outerHTML());

        history.execute(new RemoveNodeCommand(div, first));
        System.out.print("Видалили: " + div.outerHTML());

        history.undo();
        System.out.print("Скасували видалення: " + div.outerHTML());

        history.undo();
        System.out.print("Скасували додавання: " + div.outerHTML());
    }
}