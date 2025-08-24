package cs3500.pokerpolygons;

import org.junit.Test;

import cs3500.pokerpolygons.model.hw02.RankComparator;

import static org.junit.Assert.assertEquals;

/**
 * Represents examples and tests for RankComparator.
 */
public class RankComparatorTest {

  @Test
  public void testRankComparator() {
    RankComparator rankComparator = new RankComparator();
    assertEquals(-1, rankComparator.compare(5, 9));
    assertEquals(0, rankComparator.compare(3, 3));
    assertEquals(1, rankComparator.compare(13, 11));
    assertEquals(-1, rankComparator.compare(1, 14));
  }
}
