package edu.luc.etl.cs313.misc.boundedcounter.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Comparator;
import org.junit.jupiter.api.Test;

public class Java8Test {

  @Test
  public void testLambda() {
    final Comparator<Integer> c = (x, y) -> x - y;
    assertEquals(0, c.compare(3, 3));
  }
}
