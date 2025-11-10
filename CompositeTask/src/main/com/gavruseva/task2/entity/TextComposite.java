package main.com.gavruseva.task2.entity;

import java.util.ArrayList;
import java.util.List;

public class TextComposite implements TextComponent {
    private final List<TextComponent> components = new ArrayList<>();
    private final ComponentType componentType;

    public TextComposite(ComponentType componentType) {
        this.componentType = componentType;
    }

    @Override
    public void addComponent(TextComponent component) {
        components.add(component);
    }

    @Override
    public void removeComponent(TextComponent component) {
        components.remove(component);
    }

    @Override
    public ComponentType getComponentType(){
        return componentType;
    }

    @Override
    public List<TextComponent> getChildren() {
        return new ArrayList<>(components);
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();
        for (TextComponent component : components) {
            builder.append(component.toString());
            switch(component.getComponentType()){
                case PARAGRAPH -> builder.append("\n\n");
                case SENTENCE, LEXEME -> builder.append("\\s");
            }
        }
        return builder.toString().trim();
    }
}
