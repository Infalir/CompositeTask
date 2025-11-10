package main.com.gavruseva.task2.parser;

import main.com.gavruseva.task2.entity.TextComponent;
import main.com.gavruseva.task2.exception.CompositeException;

public abstract class AbstractBaseParser {
  AbstractBaseParser nextParser;

  public void setNextParser(AbstractBaseParser nextParser) {
    this.nextParser = nextParser;
  }

  public abstract void parse(String text, TextComponent component) throws CompositeException;
}
