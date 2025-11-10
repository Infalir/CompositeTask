package main.com.gavruseva.task2.entity;

import java.util.Collections;
import java.util.List;

public class TextLeaf implements TextComponent{
    private final char component;
    private final ComponentType type;
    public TextLeaf(char component, ComponentType type) {
        this.component = component;
        this.type = type;
    }

    @Override
    public void addComponent(TextComponent component) {
        throw new UnsupportedOperationException("Can't add component to a leaf");
    }

    @Override
    public void removeComponent(TextComponent component) {
        throw new UnsupportedOperationException("Can't remove component from a leaf");
    }

    @Override
    public List<TextComponent> getChildren() {
        return Collections.emptyList();
    }

    @Override
    public ComponentType getComponentType() {
        return type;
    }

    @Override
    public String toString() {
        return String.valueOf(component);
    }
}
