package cs3500.pokerpolygons.model.hw02;

/**
 * Represents the behaviors of a playing card with a suit and rank.
 */
public interface PlayingCard extends Card {
  /**
   * Returns the Suit of the card (♣, ♠, ♡, ♢).
   * @return suit of card
   */
  public PokerCard.Suit getSuit();

  /**
   * Returns the value of the card as an integer from 1-13.
   * @return the rank of the card
   */
  public int getRank();
}
