package collections.cardgame;

import java.util.*;

/** Five-card draw hand ranking, including kickers and ace-low straights. */
public final class Poker {
    public enum Rank { HIGH_CARD, ONE_PAIR, TWO_PAIR, THREE_OF_A_KIND, STRAIGHT,
        FLUSH, FULL_HOUSE, FOUR_OF_A_KIND, STRAIGHT_FLUSH }
    public record HandValue(Rank rank, List<Integer> kickers) implements Comparable<HandValue> {
        public HandValue { kickers = List.copyOf(kickers); }
        @Override public int compareTo(HandValue other) {
            int result = rank.compareTo(other.rank);
            for (int i = 0; result == 0 && i < kickers.size(); i++)
                result = Integer.compare(kickers.get(i), other.kickers.get(i));
            return result;
        }
    }
    private Poker() { }
    public static HandValue evaluate(List<Card> hand) {
        if (hand.size() != 5 || new HashSet<>(hand).size() != 5)
            throw new IllegalArgumentException("Five distinct cards required");
        Map<Integer, Integer> counts = new HashMap<>();
        hand.forEach(card -> counts.merge(card.rank(), 1, Integer::sum));
        List<Integer> ranks = new ArrayList<>(counts.keySet());
        ranks.sort(Comparator.reverseOrder());
        boolean flush = hand.stream().allMatch(card -> card.suit() == hand.get(0).suit());
        int straightHigh = 0;
        if (ranks.size() == 5) {
            if (ranks.get(0) - ranks.get(4) == 4) straightHigh = ranks.get(0);
            else if (ranks.equals(List.of(14, 5, 4, 3, 2))) straightHigh = 5;
        }
        if (flush && straightHigh > 0) return new HandValue(Rank.STRAIGHT_FLUSH, List.of(straightHigh));
        ranks.sort(Comparator.<Integer>comparingInt(counts::get).reversed()
                .thenComparing(Comparator.reverseOrder()));
        int largest = counts.get(ranks.get(0));
        Rank rank;
        if (largest == 4) rank = Rank.FOUR_OF_A_KIND;
        else if (largest == 3 && counts.size() == 2) rank = Rank.FULL_HOUSE;
        else if (flush) rank = Rank.FLUSH;
        else if (straightHigh > 0) return new HandValue(Rank.STRAIGHT, List.of(straightHigh));
        else if (largest == 3) rank = Rank.THREE_OF_A_KIND;
        else if (largest == 2 && counts.size() == 3) rank = Rank.TWO_PAIR;
        else if (largest == 2) rank = Rank.ONE_PAIR;
        else rank = Rank.HIGH_CARD;
        return new HandValue(rank, ranks);
    }
    /** Keep made straights/flushes; otherwise retain repeated ranks and draw up to three. */
    public static void draw(List<Card> hand, Deque<Card> deck) {
        if (evaluate(hand).rank().compareTo(Rank.STRAIGHT) >= 0) return;
        List<Card> discards = new ArrayList<>();
        List<Integer> ranks = hand.stream().map(Card::rank).toList();
        for (Card card : hand) {
            if (Collections.frequency(ranks, card.rank()) == 1 && discards.size() < 3) discards.add(card);
        }
        if (deck.size() < discards.size()) throw new IllegalArgumentException("Not enough replacement cards");
        hand.removeAll(discards);
        for (int i = 0; i < discards.size(); i++) hand.add(deck.removeFirst());
        Collections.sort(hand);
    }
}
