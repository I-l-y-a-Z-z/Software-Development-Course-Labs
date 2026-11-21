package exercise2;

import java.util.Iterator;
import java.util.NoSuchElementException;

/** Fixed-capacity collection, adapted from the supplied Kirkpatrick/Sprague starter. */
public class PairList<F, S> implements Iterable<Pair<F, S>> {
    public static final int CAPACITY = 10;
    private final Pair<F, S>[] pairs;
    private int size;
    @SuppressWarnings("unchecked")
    public PairList() { pairs = (Pair<F, S>[]) new Pair<?, ?>[CAPACITY]; }
    public boolean addPair(F first, S second) {
        if (size == pairs.length) return false;
        pairs[size++] = new Pair<>(first, second);
        return true;
    }
    @Override
    public Iterator<Pair<F, S>> iterator() { return new PairListIterator(); }
    private class PairListIterator implements Iterator<Pair<F, S>> {
        private int index;
        private boolean canRemove;
        @Override
        public boolean hasNext() { return index < size; }
        @Override
        public Pair<F, S> next() {
            if (!hasNext()) throw new NoSuchElementException();
            canRemove = true;
            return pairs[index++];
        }
        @Override
        public void remove() {
            if (!canRemove) throw new IllegalStateException("Call next before remove");
            int removed = --index;
            System.arraycopy(pairs, removed + 1, pairs, removed, size - removed - 1);
            pairs[--size] = null;
            canRemove = false;
        }
    }
}
