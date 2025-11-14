package main.com.gavruseva.task2.service.impl;

import main.com.gavruseva.task2.entity.ComponentType;
import main.com.gavruseva.task2.entity.TextComponent;
import main.com.gavruseva.task2.entity.TextComposite;
import main.com.gavruseva.task2.service.TextService;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.*;

public class TextServiceImpl implements TextService {
  private final static Logger logger = LogManager.getLogger();

  @Override
  public List<TextComponent> sentencesByAmountOfLexemes(TextComponent text) {
    logger.info("Sorting by amount of lexemes has begun");
    List<TextComponent> sentences = new ArrayList<>();

    for (TextComponent paragraph : text.getChildren()) {
      for (TextComponent sentence : paragraph.getChildren()) {
        sentences.add(sentence);
      }
    }
    sentences.sort(Comparator.comparingInt(sentence -> (int) sentence.getChildren().stream()
                    .filter(lexeme -> lexeme.getComponentType() == ComponentType.LEXEME)
                    .count()
    ));

    logger.info("The result of sorting {}", sentences);
    return sentences;
  }

  @Override
  public TextComponent swapFirstAndLastLexemesInSentences(TextComponent text) {
    logger.info("Swapping of first and last lexemes in sentences has begun");
    TextComposite finalText = new TextComposite(ComponentType.TEXT);

    for (TextComponent paragraph : text.getChildren()) {
      TextComposite newParagraph = new TextComposite(ComponentType.PARAGRAPH);
      for (TextComponent sentence : paragraph.getChildren()) {
        TextComposite newSentence = new TextComposite(ComponentType.SENTENCE);
        List<TextComponent> lexemes = sentence.getChildren();
        if (lexemes.size() <= 1) {
          lexemes.forEach(newSentence::addComponent);
        } else {
          TextComponent firstLexeme = lexemes.get(0);
          TextComponent lastLexeme = lexemes.get(lexemes.size() - 1);
          newSentence.addComponent(lastLexeme);
          for (int i = 1; i < lexemes.size() - 1; i++) {
            newSentence.addComponent(lexemes.get(i));
          }
          newSentence.addComponent(firstLexeme);
        }
        newParagraph.addComponent(newSentence);
      }
      finalText.addComponent(newParagraph);
    }

    logger.info("The result of swapping {}", finalText);
    return finalText;
  }

  @Override
  public int findMaxAmountSentencesWithSameWords(TextComponent text){
    logger.info("Finding the maximum amount of sentences with repeated words has begun");
    Map<String, Integer> wordCount = new HashMap<>();

    for(TextComponent paragraph: text.getChildren()){
      for(TextComponent sentence: paragraph.getChildren()){
        Set<String> uniqueWordsInSentence = new HashSet<>();
        for(TextComponent lexeme: sentence.getChildren()){
          for(TextComponent wordOrPunct: lexeme.getChildren()){
            if(wordOrPunct.getComponentType() == ComponentType.WORD){
              StringBuilder wordBuilder = new StringBuilder();
              for(TextComponent letter : wordOrPunct.getChildren()) {
                wordBuilder.append(letter.toString());
              }
              String word = wordBuilder.toString().toLowerCase();
              if(!word.trim().isEmpty()) {
                uniqueWordsInSentence.add(word);
              }
            }
          }
        }
        for(String word : uniqueWordsInSentence){
          wordCount.put(word, wordCount.getOrDefault(word, 0) + 1);
        }
      }
    }

    int maxWords = wordCount.values().stream().mapToInt(Integer::intValue).max().orElse(0);
    logger.info("The maximum amount of sentences {}", maxWords);
    return maxWords;
  }
}
