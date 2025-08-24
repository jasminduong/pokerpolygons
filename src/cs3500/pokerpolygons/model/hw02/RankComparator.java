package cs3500.pokerpolygons.model.hw02;

import java.util.Comparator;

/**
 * Represents a function object that compares the rank of two cards.
 */
public class RankComparator implements Comparator<Integer> {

  @Override
  public int compare(Integer o1, Integer o2) {
    if (o1 < o2) {
      return -1;
    } else if (o1 == o2) {
      return 0;
    } else {
      return 1;
    }
  }
}
