package main.com.gavruseva.task2.parser;

import main.com.gavruseva.task2.entity.ComponentType;
import main.com.gavruseva.task2.entity.TextComponent;
import main.com.gavruseva.task2.entity.TextComposite;
import main.com.gavruseva.task2.entity.TextLeaf;
import main.com.gavruseva.task2.exception.CompositeException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class WordAndPunctuationParser extends AbstractBaseParser{
  private final static Logger logger = LogManager.getLogger();
  private static final String WORD_REGEX = "[^.!?,–—\\-]+";
  private static final String PUNCTUATION_REGEX = "\\.|!|\\?|\\.{3}|,|–|—|\\-";

  @Override
  public void parse(String lexeme, TextComponent component) {
    Matcher wordMatcher = Pattern.compile(WORD_REGEX).matcher(lexeme);
    Matcher punctuationMatcher = Pattern.compile(PUNCTUATION_REGEX).matcher(lexeme);

    while (wordMatcher.find()) {
      String word = wordMatcher.group();
      TextComposite wordComponent = new TextComposite(ComponentType.WORD);
      logger.info("Word {} has been created", word);
      component.addComponent(wordComponent);
      nextParser.parse(word, wordComponent);
    }

    while (punctuationMatcher.find()) {
      String punctuation = punctuationMatcher.group();
      TextComponent punctuationComponent = new TextLeaf(punctuation.charAt(0), ComponentType.PUNCTUATION);
      logger.info("Punctuation mark {} has been created", punctuation);
      component.addComponent(punctuationComponent);
    }
  }
}
