package main.com.gavruseva.task2.reader;

import main.com.gavruseva.task2.exception.CompositeException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Path;

public class TextReader {
  private final static Logger logger = LogManager.getLogger();

  public String readTextFromFile(String filePath) throws CompositeException{
    try{
      return Files.readString(Path.of(ClassLoader.getSystemResource(filePath).toURI()));
    }
    catch(IOException | URISyntaxException | NullPointerException e){
      logger.error("Unable to read text from file {}", filePath);
      throw new CompositeException(e.getMessage());
    }
  }
}
