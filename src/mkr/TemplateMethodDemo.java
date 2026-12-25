package mkr;

import task5.*;

public class TemplateMethodDemo {
    public static void main(String[] args) {
        LightElementNode div = new LightElementNode(
                "div", DisplayType.BLOCK, ClosingType.PAIRED, "box") {
            @Override protected void onCreated() { System.out.println("OnCreated"); }
            @Override protected void onInserted(LightNode c) { System.out.println("OnInserted"); }
            @Override protected void onRemoved(LightNode c) { System.out.println("OnRemoved"); }
            @Override protected void onClassListApplied() { System.out.println("OnClassListApplied"); }
        };

        LightTextNode text = new LightTextNode("Привіт") {
            @Override protected void onTextRendered() { System.out.println("OnTextRendered"); }
        };

        div.add(text);
        System.out.println(div.outerHTML());
        div.remove(text);
        System.out.println(div.outerHTML());
    }
}