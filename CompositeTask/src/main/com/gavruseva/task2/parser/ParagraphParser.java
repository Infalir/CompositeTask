package main.com.gavruseva.task2.parser;

import main.com.gavruseva.task2.entity.ComponentType;
import main.com.gavruseva.task2.entity.TextComponent;
import main.com.gavruseva.task2.entity.TextComposite;
import main.com.gavruseva.task2.exception.CompositeException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ParagraphParser extends AbstractBaseParser{
  private final static Logger logger = LogManager.getLogger();
  private static final String PARAGRAPH_REGEX = "\\t";

  @Override
  public void parse(String text, TextComponent component) {
    String[] paragraphs = text.split(PARAGRAPH_REGEX);
    for (String paragraph : paragraphs) {
      TextComposite paragraphComponent = new TextComposite(ComponentType.PARAGRAPH);
      component.addComponent(paragraphComponent);
      logger.info("Paragraph {} has been created", paragraph);
      nextParser.parse(paragraph, component);
    }
  }
}
