package main.com.gavruseva.task2.parser;

import main.com.gavruseva.task2.entity.ComponentType;
import main.com.gavruseva.task2.entity.TextComponent;
import main.com.gavruseva.task2.entity.TextLeaf;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LetterParser extends AbstractBaseParser {
  private final static Logger logger = LogManager.getLogger();

  @Override
  public void parse(String word, TextComponent component) {
    char[] letters = word.toCharArray();
    for (char letter : letters) {
      TextLeaf newLetter = new TextLeaf(letter, ComponentType.LETTER);
      logger.info("Letter {} has been created", letter);
      component.addComponent(newLetter);
    }
  }
}
