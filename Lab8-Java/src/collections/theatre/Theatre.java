package collections.theatre;

import java.util.*;

public class Theatre {
    private final String name;
    private final int seatsPerRow;
    private final TreeSet<Seat> seats = new TreeSet<>();

    public static final class Seat implements Comparable<Seat> {
        private final String seatNumber;
        private boolean reserved;
        public Seat(char row, int number) {
            if (row < 'A' || row > 'Z' || number < 1 || number > 999)
                throw new IllegalArgumentException("Invalid seat");
            seatNumber = "%c%03d".formatted(row, number);
        }
        public String getSeatNumber() { return seatNumber; }
        public boolean isReserved() { return reserved; }
        @Override public int compareTo(Seat other) { return seatNumber.compareTo(other.seatNumber); }
        @Override public boolean equals(Object other) {
            return other instanceof Seat seat && seatNumber.equals(seat.seatNumber);
        }
        @Override public int hashCode() { return seatNumber.hashCode(); }
        @Override public String toString() { return seatNumber + (reserved ? "[X]" : "[ ]"); }
    }
    public Theatre(String name, int rows, int totalSeats) {
        if (rows < 1 || rows > 26 || totalSeats < rows || totalSeats % rows != 0 || totalSeats / rows > 999)
            throw new IllegalArgumentException("Use 1-26 uniform rows, each with 1-999 seats");
        this.name = Objects.requireNonNull(name);
        seatsPerRow = totalSeats / rows;
        for (int row = 0; row < rows; row++)
            for (int number = 1; number <= seatsPerRow; number++) seats.add(new Seat((char) ('A' + row), number));
    }
    public Set<Seat> getSeats() { return Collections.unmodifiableSortedSet(seats); }
    public boolean reserveSeat(char row, int number) {
        Seat key = new Seat(row, number);
        Seat seat = seats.ceiling(key);
        if (seat == null || !seat.equals(key) || seat.reserved) return false;
        seat.reserved = true;
        return true;
    }
    /** Reserve the first available seats in the rectangle, all or nothing; adjacency is not required. */
    public List<Seat> reserveSeats(int count, char firstRow, char lastRow, int firstSeat, int lastSeat) {
        char theatreLastRow = seats.last().seatNumber.charAt(0);
        if (count < 1 || firstRow < 'A' || lastRow > theatreLastRow || firstRow > lastRow
                || firstSeat < 1 || lastSeat > seatsPerRow || firstSeat > lastSeat)
            throw new IllegalArgumentException("Invalid reservation range");
        List<Seat> available = new ArrayList<>();
        for (Seat seat : seats.subSet(new Seat(firstRow, firstSeat), true, new Seat(lastRow, lastSeat), true)) {
            int number = Integer.parseInt(seat.seatNumber.substring(1));
            if (!seat.reserved && number >= firstSeat && number <= lastSeat) available.add(seat);
            if (available.size() == count) break;
        }
        if (available.size() != count) return List.of();
        available.forEach(seat -> seat.reserved = true);
        return List.copyOf(available);
    }
    public void printSeatMap() {
        System.out.println(name + " — [X] reserved, [ ] available");
        char row = 'A';
        for (Seat seat : seats) {
            if (seat.seatNumber.charAt(0) != row) { System.out.println(); row = seat.seatNumber.charAt(0); }
            System.out.print(seat + " ");
        }
        System.out.println();
    }
}
