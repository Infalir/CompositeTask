package main.com.gavruseva.task2.parser;

import main.com.gavruseva.task2.entity.ComponentType;
import main.com.gavruseva.task2.entity.TextComponent;
import main.com.gavruseva.task2.entity.TextComposite;
import main.com.gavruseva.task2.exception.CompositeException;

public class SentenceParser extends AbstractBaseParser{
  private static final String SENTENCE_REGEX = "(?<=\\.|\\?|!|\\.{3})\\s";
  @Override
  public void parse(String paragraph, TextComponent component) throws CompositeException {
    String[] sentences = paragraph.split(SENTENCE_REGEX);
    for (String sentence : sentences) {
      TextComposite newComponent = new TextComposite(ComponentType.SENTENCE);
      component.addComponent(newComponent);
      nextParser.parse(sentence, component);
    }
  }
}
