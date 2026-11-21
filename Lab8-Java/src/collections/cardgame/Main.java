package collections.cardgame;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<Card> cards = Card.standardDeck();
        Collections.shuffle(cards, new Random(8));
        Collections.rotate(cards, 13); // Cut the shuffled deck.
        Deque<Card> deck = new ArrayDeque<>(cards);
        List<List<Card>> hands = new ArrayList<>();
        for (int player = 0; player < 4; player++) hands.add(new ArrayList<>());
        for (int round = 0; round < 5; round++)
            for (List<Card> hand : hands) hand.add(deck.removeFirst());
        List<Poker.HandValue> values = new ArrayList<>();
        for (int i = 0; i < hands.size(); i++) {
            List<Card> hand = hands.get(i);
            Collections.sort(hand);
            System.out.println("Player " + (i + 1) + " dealt " + hand + " " + Poker.evaluate(hand));
            Poker.draw(hand, deck);
            Poker.HandValue value = Poker.evaluate(hand);
            values.add(value);
            System.out.println("After drawing: " + hand + " " + value);
        }
        Poker.HandValue best = Collections.max(values);
        for (int i = 0; i < values.size(); i++)
            if (values.get(i).compareTo(best) == 0) System.out.println("Winner: player " + (i + 1));
    }
}
