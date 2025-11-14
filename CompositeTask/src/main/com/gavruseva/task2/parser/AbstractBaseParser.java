package main.com.gavruseva.task2.parser;

import main.com.gavruseva.task2.entity.TextComponent;
import main.com.gavruseva.task2.exception.CompositeException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class AbstractBaseParser {
  AbstractBaseParser nextParser;
  private final static Logger logger = LogManager.getLogger();

  public void setNextParser(AbstractBaseParser nextParser) {
    logger.info("The next parser {} has been set", nextParser.getClass().getSimpleName());
    this.nextParser = nextParser;
  }

  public abstract void parse(String text, TextComponent component);
}
