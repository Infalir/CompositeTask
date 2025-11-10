package main.com.gavruseva.task2.parser;

import main.com.gavruseva.task2.entity.ComponentType;
import main.com.gavruseva.task2.entity.TextComponent;
import main.com.gavruseva.task2.entity.TextLeaf;

public class LetterParser extends AbstractBaseParser {
  @Override
  public void parse(String word, TextComponent component) {
    char[] letters = word.toCharArray();
    for (char letter : letters) {
      TextLeaf newLetter = new TextLeaf(letter, ComponentType.LETTER);
      component.addComponent(newLetter);
    }
  }
}
