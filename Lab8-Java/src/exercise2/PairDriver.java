package exercise2;

/** Final, type-safe version of the supplied stadium example. */
public class PairDriver {
    public static void main(String[] args) {
        // Generic array creation is unavailable; the array only receives typed pairs below.
        @SuppressWarnings("unchecked")
        Pair<String, Integer>[] stadiums = (Pair<String, Integer>[]) new Pair<?, ?>[3];
        stadiums[0] = new Pair<>("Bridgeforth Stadium", 25000);
        stadiums[1] = new Pair<>("Michigan Stadium", 109901);
        // The starter stored "66,233" as a String, causing a ClassCastException.
        stadiums[2] = new Pair<>("Lane Stadium", 66233);
        System.out.println(largestStadium(stadiums));
    }
    public static String largestStadium(Pair<String, Integer>[] stadiums) {
        int maxSize = Integer.MIN_VALUE;
        String largest = null;
        for (Pair<String, Integer> stadium : stadiums) {
            // Generics make the return types known; Integer is unboxed automatically.
            int size = stadium.getSecond();
            if (size > maxSize) { largest = stadium.getFirst(); maxSize = size; }
        }
        return largest;
    }
}
