package main.com.gavruseva.task2.service.impl;

import main.com.gavruseva.task2.entity.ComponentType;
import main.com.gavruseva.task2.entity.TextComponent;
import main.com.gavruseva.task2.entity.TextComposite;
import main.com.gavruseva.task2.entity.TextLeaf;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

public class TextServiceImplTest {
  private TextServiceImpl textService;
  private TextComponent testText;

  @BeforeEach
  public void setUp() {
    textService = new TextServiceImpl();
    testText = createTestTextStructure();
  }

  @Test
  public void testSentencesByAmountOfLexemes() {
    List<TextComponent> sortedSentences = textService.sentencesByAmountOfLexemes(testText);
    assertEquals(2, sortedSentences.size());
    int secondSentenceLexemeCount = sortedSentences.get(1).getChildren().size();
    assertEquals(4, secondSentenceLexemeCount);
  }

  @Test
  public void testSwapFirstAndLastLexemesInSentences() {
    TextComponent result = textService.swapFirstAndLastLexemesInSentences(testText);
    String resultText = result.toString();
    assertTrue(resultText.contains("world Hello"));
  }

  @Test
  public void testFindMaxAmountSentencesWithSameWords() {
    TextComposite testTextWithRepeats = new TextComposite(ComponentType.TEXT);
    TextComposite paragraph = new TextComposite(ComponentType.PARAGRAPH);
    TextComposite sentence1 = new TextComposite(ComponentType.SENTENCE);

    sentence1.addComponent(createWordLexeme("hello"));
    sentence1.addComponent(createWordLexeme("world"));
    sentence1.addComponent(createWordLexeme("hello"));
    sentence1.addComponent(createPunctuationLexeme("."));

    TextComposite sentence2 = new TextComposite(ComponentType.SENTENCE);
    sentence2.addComponent(createWordLexeme("hello"));
    sentence2.addComponent(createWordLexeme("there"));
    sentence2.addComponent(createPunctuationLexeme("."));

    TextComposite sentence3 = new TextComposite(ComponentType.SENTENCE);
    sentence3.addComponent(createWordLexeme("hello"));
    sentence3.addComponent(createWordLexeme("world"));
    sentence3.addComponent(createPunctuationLexeme("."));

    paragraph.addComponent(sentence1);
    paragraph.addComponent(sentence2);
    paragraph.addComponent(sentence3);
    testTextWithRepeats.addComponent(paragraph);

    int maxAmount = textService.findMaxAmountSentencesWithSameWords(testTextWithRepeats);
    assertEquals(3, maxAmount);
  }

  @Test
  public void testEmptyTextSentenceSort() {
    TextComposite emptyText = new TextComposite(ComponentType.TEXT);
    List<TextComponent> emptySorted = textService.sentencesByAmountOfLexemes(emptyText);
    assertTrue(emptySorted.isEmpty());
  }

  @Test
  public void testEmptyTextSwap(){
    TextComposite emptyText = new TextComposite(ComponentType.TEXT);
    TextComponent emptySwapped = textService.swapFirstAndLastLexemesInSentences(emptyText);
    assertNotNull(emptySwapped);
  }

  @Test
  public void testEmptyTextFind(){
    TextComposite emptyText = new TextComposite(ComponentType.TEXT);
    int emptyMax = textService.findMaxAmountSentencesWithSameWords(emptyText);
    assertEquals(0, emptyMax);
  }

  @Test
  public void testSingleLexemeSentence() {
    TextComposite singleLexemeText = new TextComposite(ComponentType.TEXT);
    TextComposite paragraph = new TextComposite(ComponentType.PARAGRAPH);
    TextComposite sentence = new TextComposite(ComponentType.SENTENCE);

    sentence.addComponent(createWordLexeme("Hello"));
    sentence.addComponent(createPunctuationLexeme("."));
    paragraph.addComponent(sentence);
    singleLexemeText.addComponent(paragraph);

    TextComponent swapped = textService.swapFirstAndLastLexemesInSentences(singleLexemeText);
    String result = swapped.toString();
    assertTrue(result.contains("Hello"));
  }

  @Test
  public void testSentenceWithOnlyPunctuationSort() {
    TextComposite punctuationOnlyText = new TextComposite(ComponentType.TEXT);
    TextComposite paragraph = new TextComposite(ComponentType.PARAGRAPH);
    TextComposite sentence = new TextComposite(ComponentType.SENTENCE);

    sentence.addComponent(createPunctuationLexeme("!"));
    paragraph.addComponent(sentence);
    punctuationOnlyText.addComponent(paragraph);
    List<TextComponent> sorted = textService.sentencesByAmountOfLexemes(punctuationOnlyText);
    assertEquals(1, sorted.size());
  }

  @Test
  public void testSentenceWithOnlyPunctuationFind(){
    TextComposite punctuationOnlyText = new TextComposite(ComponentType.TEXT);
    TextComposite paragraph = new TextComposite(ComponentType.PARAGRAPH);
    TextComposite sentence = new TextComposite(ComponentType.SENTENCE);

    sentence.addComponent(createPunctuationLexeme("!"));
    paragraph.addComponent(sentence);
    punctuationOnlyText.addComponent(paragraph);

    int maxAmount = textService.findMaxAmountSentencesWithSameWords(punctuationOnlyText);
    assertEquals(0, maxAmount);
  }

  private TextComponent createTestTextStructure() {
    TextComposite text = new TextComposite(ComponentType.TEXT);
    TextComposite paragraph = new TextComposite(ComponentType.PARAGRAPH);

    TextComposite sentence1 = new TextComposite(ComponentType.SENTENCE);
    sentence1.addComponent(createWordLexeme("Hello"));
    sentence1.addComponent(createWordLexeme("world"));
    sentence1.addComponent(createPunctuationLexeme("!"));

    TextComposite sentence2 = new TextComposite(ComponentType.SENTENCE);
    sentence2.addComponent(createWordLexeme("I"));
    sentence2.addComponent(createWordLexeme("am"));
    sentence2.addComponent(createWordLexeme("fine"));
    sentence2.addComponent(createPunctuationLexeme("!"));

    paragraph.addComponent(sentence1);
    paragraph.addComponent(sentence2);
    text.addComponent(paragraph);

    return text;
  }

  private TextComponent createWordLexeme(String word) {
    TextComposite lexeme = new TextComposite(ComponentType.LEXEME);
    TextComposite wordComponent = new TextComposite(ComponentType.WORD);

    for (char c : word.toCharArray()) {
      wordComponent.addComponent(new TextLeaf(c, ComponentType.LETTER));
    }

    lexeme.addComponent(wordComponent);
    return lexeme;
  }

  private TextComponent createPunctuationLexeme(String punctuation) {
    TextComposite lexeme = new TextComposite(ComponentType.LEXEME);

    for (char c : punctuation.toCharArray()) {
      lexeme.addComponent(new TextLeaf(c, ComponentType.PUNCTUATION));
    }

    return lexeme;
  }
}