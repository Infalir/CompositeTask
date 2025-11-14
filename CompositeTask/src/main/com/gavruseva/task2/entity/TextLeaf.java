package main.com.gavruseva.task2.entity;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Collections;
import java.util.List;

public class TextLeaf implements TextComponent{
  private final char component;
  private final ComponentType type;
  private final static Logger logger = LogManager.getLogger();

  public TextLeaf(char component, ComponentType type) {
    logger.info("Creating a leaf component with a type {} and text {}", type, component);
    this.component = component;
    this.type = type;
  }

  @Override
  public void addComponent(TextComponent component) {
    logger.error("Can't add a child component to a leaf");
    throw new UnsupportedOperationException("Can't add component to a leaf");
  }

  @Override
  public void removeComponent(TextComponent component) {
    logger.error("Can't remove a child component from a leaf");
    throw new UnsupportedOperationException("Can't remove component from a leaf");
  }

  @Override
  public List<TextComponent> getChildren() {
    logger.warn("Returning an empty list of children from leaf component {}", component);
    return Collections.emptyList();
  }

  @Override
  public ComponentType getComponentType() {
    logger.info("Returning a leaf component type {}", type);
    return type;
  }

  @Override
  public String toString() {
    return String.valueOf(component);
  }
}
