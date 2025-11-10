package main.com.gavruseva.task2.reader;

import main.com.gavruseva.task2.exception.CompositeException;

import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Path;

public class TextReader {
  public String readTextFromFile(String filePath) throws CompositeException{
    try{
      return Files.readString(Path.of(ClassLoader.getSystemResource(filePath).toURI()));
    }
    catch(IOException | URISyntaxException | NullPointerException e){
      throw new CompositeException(e.getMessage());
    }
  }
}
