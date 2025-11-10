package main.com.gavruseva.task2;

import main.com.gavruseva.task2.entity.ComponentType;
import main.com.gavruseva.task2.entity.TextComponent;
import main.com.gavruseva.task2.entity.TextComposite;
import main.com.gavruseva.task2.exception.CompositeException;
import main.com.gavruseva.task2.reader.TextReader;
import main.com.gavruseva.task2.parser.*;

import java.util.concurrent.CompletionException;

public class Main {
    private static final String FILE_PATH = "data/text.txt";

    public static void main(String[] args) {
        try {
            TextReader reader = new TextReader();
            String text = reader.readTextFromFile(FILE_PATH);
            LetterParser letterParser = new LetterParser();
            WordAndPunctuationParser wordAndPunctuationParser = new WordAndPunctuationParser();
            LexemeParser lexemeParser = new LexemeParser();
            SentenceParser sentenceParser = new SentenceParser();
            ParagraphParser paragraphParser = new ParagraphParser();

            paragraphParser.setNextParser(sentenceParser);
            sentenceParser.setNextParser(lexemeParser);
            lexemeParser.setNextParser(wordAndPunctuationParser);
            wordAndPunctuationParser.setNextParser(letterParser);
            TextComponent textComposite = new TextComposite(ComponentType.TEXT);
            paragraphParser.parse(text, textComposite);
            System.out.println(textComposite);

            String textCompositeString = textComposite.toString();

        } catch (CompositeException e) {
            e.printStackTrace();
        }

    }
}