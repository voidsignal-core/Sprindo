package ca.uqam.sprindo.util;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import org.junit.Assert;
import org.junit.Test;

public class DateUtilsTest {

  /**
   * Teste la fonction.
   */
  @Test
  public void parseDateTest() {
    Assert.assertEquals("Les dates sont inégales",
        DateUtils.parseDate("2018-04-15"), LocalDate.of(2018, 4, 15));
  }

  /**
   * Regarde le cas null du paramètre
   */
  @Test(expected = NullPointerException.class)
  public void parseDateTestNull() {
    DateUtils.parseDate(null);
  }

  /**
   * Regarde le cas vide du paramètre
   */
  @Test(expected = DateTimeParseException.class)
  public void parseDateTestVide() {
    DateUtils.parseDate("");
  }
}
