package main.com.gavruseva.task2.parser;

import main.com.gavruseva.task2.entity.ComponentType;
import main.com.gavruseva.task2.entity.TextComponent;
import main.com.gavruseva.task2.entity.TextComposite;
import main.com.gavruseva.task2.exception.CompositeException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class SentenceParser extends AbstractBaseParser{
  private final static Logger logger = LogManager.getLogger();
  private static final String SENTENCE_REGEX = "(?<=\\.|\\?|!|\\.{3})\\s";

  @Override
  public void parse(String paragraph, TextComponent component) {
    String[] sentences = paragraph.split(SENTENCE_REGEX);
    for (String sentence : sentences) {
      TextComposite newComponent = new TextComposite(ComponentType.SENTENCE);
      component.addComponent(newComponent);
      logger.info("Sentence {} has been created", sentence);
      nextParser.parse(sentence, component);
    }
  }
}
