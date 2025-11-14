package main.com.gavruseva.task2.parser;

import main.com.gavruseva.task2.entity.ComponentType;
import main.com.gavruseva.task2.entity.TextComponent;
import main.com.gavruseva.task2.entity.TextComposite;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ParserTest {
  private LetterParser letterParser;
  private WordAndPunctuationParser wordAndPunctuationParser;
  private LexemeParser lexemeParser;
  private SentenceParser sentenceParser;
  private ParagraphParser paragraphParser;

  @BeforeEach
  public void setUp() {
    letterParser = new LetterParser();
    wordAndPunctuationParser = new WordAndPunctuationParser();
    lexemeParser = new LexemeParser();
    sentenceParser = new SentenceParser();
    paragraphParser = new ParagraphParser();

    paragraphParser.setNextParser(sentenceParser);
    sentenceParser.setNextParser(lexemeParser);
    lexemeParser.setNextParser(wordAndPunctuationParser);
    wordAndPunctuationParser.setNextParser(letterParser);
  }

  @Test
  public void testLetterParser() {
    TextComposite parent = new TextComposite(ComponentType.WORD);
    String word = "fun";
    letterParser.parse(word, parent);
    List<TextComponent> actualLetters = parent.getChildren();
    assertEquals(3, actualLetters.size());
    assertEquals(ComponentType.LETTER, actualLetters.getFirst().getComponentType());
    assertEquals("f", actualLetters.getFirst().toString());
  }

  @Test
  public void testWordAndPunctuationParser() {
    TextComposite parent = new TextComposite(ComponentType.LEXEME);
    String lexeme = "Hi!";
    wordAndPunctuationParser.parse(lexeme, parent);
    List<TextComponent> actualWords = parent.getChildren();
    assertEquals(2, actualWords.size());
    assertEquals(ComponentType.WORD, actualWords.getFirst().getComponentType());
    assertEquals(ComponentType.PUNCTUATION, actualWords.getLast().getComponentType());
    assertEquals("Hi", actualWords.getFirst().toString());
  }

  @Test
  public void testLexemeParser() {
    TextComposite parent = new TextComposite(ComponentType.SENTENCE);
    String sentence = "Hello, world!";
    lexemeParser.parse(sentence, parent);
    List<TextComponent> actualLexemes = parent.getChildren();
    System.out.println(actualLexemes);
    assertEquals(2, actualLexemes.size());
    assertEquals(ComponentType.LEXEME, actualLexemes.getFirst().getComponentType());
    assertEquals(ComponentType.LEXEME, actualLexemes.getLast().getComponentType());
    assertEquals("Hello,", actualLexemes.getFirst().toString());
  }

  @Test
  public void testSentenceParser() {
    TextComposite parent = new TextComposite(ComponentType.PARAGRAPH);
    String paragraph = "Hello, world! This is me.";
    sentenceParser.parse(paragraph, parent);
    List<TextComponent> actualSentences = parent.getChildren();
    System.out.println(actualSentences);
    assertEquals(2, actualSentences.size());
    assertEquals(ComponentType.SENTENCE, actualSentences.getFirst().getComponentType());
    assertEquals(ComponentType.SENTENCE, actualSentences.getLast().getComponentType());
    assertEquals("Hello, world!", actualSentences.getFirst().toString());
  }
}