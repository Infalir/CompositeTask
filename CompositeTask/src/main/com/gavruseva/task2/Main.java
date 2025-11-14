package main.com.gavruseva.task2;

import main.com.gavruseva.task2.entity.ComponentType;
import main.com.gavruseva.task2.entity.TextComponent;
import main.com.gavruseva.task2.entity.TextComposite;
import main.com.gavruseva.task2.exception.CompositeException;
import main.com.gavruseva.task2.reader.TextReader;
import main.com.gavruseva.task2.parser.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Main {
    private final static Logger logger = LogManager.getLogger();
    private static final String FILE_PATH = "data.txt";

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
            logger.info(textComposite);

        } catch (CompositeException e) {
            logger.error("Couldn't parse the text in the file {}", FILE_PATH, e);
            e.printStackTrace();
        }

    }
}