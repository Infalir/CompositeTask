package main.com.gavruseva.task2.service;

import main.com.gavruseva.task2.entity.TextComponent;

import java.util.List;

public interface TextService {
  int findMaxAmountSentencesWithSameWords(TextComponent text);
  List<TextComponent> sentencesByAmountOfLexemes(TextComponent text);
  TextComponent swapFirstAndLastLexemesInSentences(TextComponent text);
}
