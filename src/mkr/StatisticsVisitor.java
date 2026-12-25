package mkr;

import task5.*;

public class StatisticsVisitor implements NodeVisitor {
    private int elements;
    private int texts;
    private int symbols;

    public void visitElement(LightElementNode element) { elements++; }

    public void visitText(LightTextNode text) {
        texts++;
        symbols += text.innerHTML().length();
    }

    public String report() {
        return "Елементів: " + elements + ", текстових вузлів: " + texts
                + ", символів: " + symbols;
    }
}