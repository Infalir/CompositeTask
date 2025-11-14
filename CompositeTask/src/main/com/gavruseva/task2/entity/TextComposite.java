package main.com.gavruseva.task2.entity;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.ArrayList;
import java.util.List;

public class TextComposite implements TextComponent {
  private final List<TextComponent> components = new ArrayList<>();
  private final ComponentType componentType;
  private final static Logger logger = LogManager.getLogger();

  public TextComposite(ComponentType componentType) {
    logger.info("Creating Text Composite with a type {}", componentType);
    this.componentType = componentType;
  }

  @Override
  public void addComponent(TextComponent component) {
    logger.info("Adding component with a type {}", componentType);
    components.add(component);
  }

  @Override
  public void removeComponent(TextComponent component) {
    logger.info("Removing component with a type {}", componentType);
    components.remove(component);
  }

  @Override
  public ComponentType getComponentType(){
    logger.info("Getting a component type {}", componentType);
    return componentType;
  }

  @Override
  public List<TextComponent> getChildren() {
    logger.info("Getting a list of children component with a type {} and amount {}", componentType, components.size());
    return new ArrayList<>(components);
  }

  @Override
  public String toString() {
    StringBuilder builder = new StringBuilder();
    for (TextComponent component : components) {
      builder.append(component.toString());
      switch(component.getComponentType()){
        case TEXT, PARAGRAPH:
          builder.append("\n\t");
          break;
        case SENTENCE, LEXEME:
          builder.append(" ");
          break;
      }
    }
    return builder.toString().trim();
  }
}
