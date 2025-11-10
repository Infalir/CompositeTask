package main.com.gavruseva.task2.parser;

import main.com.gavruseva.task2.entity.ComponentType;
import main.com.gavruseva.task2.entity.TextComponent;
import main.com.gavruseva.task2.entity.TextComposite;
import main.com.gavruseva.task2.exception.CompositeException;

public class ParagraphParser extends AbstractBaseParser{
  private static final String PARAGRAPH_REGEX = "\\n{2,}|\\t+";

  @Override
  public void parse(String text, TextComponent component) throws CompositeException {
    String[] paragraphs = text.split(PARAGRAPH_REGEX);
    for (String paragraph : paragraphs) {
      TextComposite paragraphComponent = new TextComposite(ComponentType.PARAGRAPH);
      component.addComponent(paragraphComponent);
      nextParser.parse(paragraph, component);
    }
  }
}
