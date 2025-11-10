package main.com.gavruseva.task2.service.impl;

import main.com.gavruseva.task2.entity.ComponentType;
import main.com.gavruseva.task2.entity.TextComponent;
import main.com.gavruseva.task2.entity.TextComposite;
import main.com.gavruseva.task2.service.TextService;
import org.w3c.dom.Text;

import java.util.*;

public class TextServiceImpl implements TextService {

  @Override
  public List<TextComponent> sentencesByAmountOfLexemes(TextComponent text){
    List<TextComponent> sentences = new ArrayList<>();
    for(TextComponent paragraph: text.getChildren()){
      sentences.addAll(paragraph.getChildren());
    }
    sentences.sort(Comparator.comparingInt(sentence -> sentence.getChildren().size()));
    return sentences;
  }

  @Override
  public TextComponent swapFirstAndLastLexemesInSentences(TextComponent text){
    TextComposite finalText = new TextComposite(ComponentType.TEXT);
    for (TextComponent paragraph : text.getChildren()) {
      TextComponent newParagraph = new TextComposite(ComponentType.PARAGRAPH);
      for (TextComponent sentence : paragraph.getChildren()) {
        TextComposite newSentence = new TextComposite(ComponentType.SENTENCE);
        List<TextComponent> lexemes = sentence.getChildren();
        if(lexemes.size() == 1){
          newSentence.addComponent(lexemes.get(0));
          newParagraph.addComponent(newSentence);
          continue;
        }
        TextComponent firstLexeme = lexemes.get(0);
        TextComponent lastLexeme = lexemes.get(lexemes.size()-1);
        newSentence.addComponent(lastLexeme);
        for (int i = 1; i < lexemes.size() - 1; i++) {
          newSentence.addComponent(lexemes.get(i));
        }
        newSentence.addComponent(firstLexeme);
        newParagraph.addComponent(newSentence);
      }
      finalText.addComponent(newParagraph);
    }
    return finalText;
  }

  @Override
  public int findMaxAmountSentencesWithSameWords(TextComponent text){
    Map<String, Integer> wordCount = new HashMap<>();
    for(TextComponent paragraph: text.getChildren()){
      for(TextComponent sentence: paragraph.getChildren()){
        List<String> words = new ArrayList<>();
        for(TextComponent lexeme: sentence.getChildren()){
          for(TextComponent child: lexeme.getChildren()){
            if(child.getComponentType() == ComponentType.WORD){
              words.add(child.toString());
            }
          }
        }
        Set<String> uniqueWords = new HashSet<String>(words);
        for(String word: uniqueWords){
          wordCount.put(word, wordCount.getOrDefault(word, 0) + 1);
        }
      }
    }
    int maxAmount = wordCount.values().stream().mapToInt(Integer::intValue).max().orElse(0);
    return maxAmount;
  }
}
