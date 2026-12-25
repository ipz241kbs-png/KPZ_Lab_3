package task5;

public interface NodeVisitor {
    void visitElement(LightElementNode element);
    void visitText(LightTextNode text);
}