package collections.theatre;

public class Main {
    public static void main(String[] args) {
        Theatre theatre = new Theatre("Campus Theatre", 5, 50);
        theatre.printSeatMap();
        System.out.println("Reserve A005: " + theatre.reserveSeat('A', 5));
        System.out.println("Reserve A005 again: " + theatre.reserveSeat('A', 5));
        System.out.println("Reserve 6 seats in rows A-C, seats 4-7: " + theatre.reserveSeats(6, 'A', 'C', 4, 7));
        theatre.printSeatMap();
    }
}
