package main.com.gavruseva.task2.parser;

import main.com.gavruseva.task2.entity.ComponentType;
import main.com.gavruseva.task2.entity.TextComponent;
import main.com.gavruseva.task2.entity.TextComposite;
import main.com.gavruseva.task2.exception.CompositeException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LexemeParser extends AbstractBaseParser{
  private final static Logger logger = LogManager.getLogger();
  private static final String LEXEME_REGEX = "(?=\\s)|(?<=\\s)";

  @Override
  public void parse(String sentence, TextComponent component){
    String[] lexemes = sentence.split(LEXEME_REGEX);
    for (String lexeme : lexemes) {
      TextComposite newComponent = new TextComposite(ComponentType.LEXEME);
      component.addComponent(newComponent);
      logger.info("Lexeme {} has been created", lexeme);
      nextParser.parse(lexeme, component);
    }
  }
}
