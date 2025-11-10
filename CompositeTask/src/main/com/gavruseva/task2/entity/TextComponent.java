package main.com.gavruseva.task2.entity;

import java.awt.*;
import java.util.List;

public interface TextComponent {
    void addComponent(TextComponent component);
    void removeComponent(TextComponent component);
    List<TextComponent> getChildren();
    ComponentType getComponentType();
}
