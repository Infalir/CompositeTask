package main.com.gavruseva.task2.reader;

import main.com.gavruseva.task2.exception.CompositeException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TextReaderTest {
  private TextReader reader;

  @BeforeEach
  public void setUp() {
    reader = new TextReader();
  }

  @Test
  public void testTextReader() throws CompositeException {
    String expectedResult = "Text text text.";
    String actualResult = reader.readTextFromFile("test.txt");
    assertEquals(expectedResult, actualResult);
  }

  @Test
  public void testTextReaderException() throws CompositeException {
    assertThrows(CompositeException.class, () -> reader.readTextFromFile("blank.txt"));
  }

}