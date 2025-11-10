package main.com.gavruseva.task2.parser;

import main.com.gavruseva.task2.entity.ComponentType;
import main.com.gavruseva.task2.entity.TextComponent;
import main.com.gavruseva.task2.entity.TextComposite;
import main.com.gavruseva.task2.exception.CompositeException;

public class LexemeParser extends AbstractBaseParser{
  private static final String LEXEME_REGEX = "\\s";
  @Override
  public void parse(String sentence, TextComponent component) throws CompositeException {
    String[] lexemes = sentence.split(LEXEME_REGEX);
    for (String lexeme : lexemes) {
      TextComposite newComponent = new TextComposite(ComponentType.LEXEME);
      component.addComponent(newComponent);
      nextParser.parse(lexeme, component);
    }
  }
}
