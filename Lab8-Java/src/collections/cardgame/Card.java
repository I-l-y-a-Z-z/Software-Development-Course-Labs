package collections.cardgame;

import java.util.ArrayList;
import java.util.List;

public record Card(Suit suit, int rank) implements Comparable<Card> {
    public enum Suit { CLUBS, DIAMONDS, HEARTS, SPADES }
    public Card {
        if (suit == null || rank < 2 || rank > 14) throw new IllegalArgumentException("Invalid card");
    }
    public static List<Card> standardDeck() {
        List<Card> deck = new ArrayList<>();
        for (Suit suit : Suit.values()) for (int rank = 2; rank <= 14; rank++) deck.add(new Card(suit, rank));
        return deck;
    }
    @Override public int compareTo(Card other) {
        int result = Integer.compare(rank, other.rank);
        return result != 0 ? result : suit.compareTo(other.suit);
    }
    @Override public String toString() {
        return (rank <= 10 ? Integer.toString(rank) : switch (rank) {
            case 11 -> "J"; case 12 -> "Q"; case 13 -> "K"; default -> "A";
        }) + "-" + suit;
    }
}
