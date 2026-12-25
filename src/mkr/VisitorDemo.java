package mkr;

import task5.*;

public class VisitorDemo {
    public static void main(String[] args) {
        LightElementNode div = new LightElementNode(
                "div", DisplayType.BLOCK, ClosingType.PAIRED);
        LightElementNode p = new LightElementNode(
                "p", DisplayType.BLOCK, ClosingType.PAIRED);
        p.add(new LightTextNode("Привіт"));
        div.add(p).add(new LightTextNode("світ"));

        StatisticsVisitor visitor = new StatisticsVisitor();
        div.accept(visitor);
        System.out.println(visitor.report());
    }
}