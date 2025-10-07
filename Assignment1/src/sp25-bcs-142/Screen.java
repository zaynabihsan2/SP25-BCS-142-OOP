public class Screen {

    private String screenName;
    private Seat[][] seats; // Jagged 2D array of seats

    //  Constructor: creates 5 jagged rows with mixed seat types
    public Screen(String screenName) {
        this.screenName = screenName;
        this.seats = new Seat[5][];

        int[] rowLengths = {5, 6, 4, 7, 3}; // Jagged row sizes
        int seatCounter = 1;

        for (int i = 0; i < seats.length; i++) {
            seats[i] = new Seat[rowLengths[i]];
            for (int j = 0; j < rowLengths[i]; j++) {
                // Assuming Seat.SeatType and Seat class are defined elsewhere
                Seat.SeatType type = assignType(i);
                String id = String.format("%d-%03d", i + 1, seatCounter++);
                double price = getPriceByType(type);
                // Assuming Seat constructor is: new Seat(id, type, price, isAvailable)
                seats[i][j] = new Seat(id, type, price, true); 
            }
        }
    }

    //  Assign seat type based on row index
    private Seat.SeatType assignType(int row) {
        switch (row) {
            case 0: return Seat.SeatType.REGULAR;
            case 1: return Seat.SeatType.PREMIUM;
            case 2: return Seat.SeatType.VIP;
            default: return Seat.SeatType.RECLINER;
        }
    }

    //  Price by seat type
    private double getPriceByType(Seat.SeatType type) {
        switch (type) {
            case REGULAR: return 500;
            case PREMIUM: return 750;
            case VIP: return 1000;
            case RECLINER: return 1200;
            default: return 0;
        }
    }

    //  Find seat by ID
    public Seat findSeatById(String id) {
        for (Seat[] row : seats) {
            for (Seat seat : row) {
                if (seat.getSeatId().equalsIgnoreCase(id)) {
                    return seat;
                }
            }
        }
        return null;
    }

    //  Find seat by coordinates
    public Seat findSeatByCoordinates(int row, int col) {
        if (row >= 0 && row < seats.length && col >= 0 && col < seats[row].length) {
            return seats[row][col];
        }
        return null;
    }

    //  Book seat by ID
    // Assuming Seat class has public boolean bookSeat()
    public boolean bookSeatById(String id) {
        Seat seat = findSeatById(id);
        return seat != null && seat.bookSeat();
    }

    //  Cancel seat by ID
    // Assuming Seat class has public boolean cancelSeat()
    public boolean cancelSeatById(String id) {
        Seat seat = findSeatById(id);
        return seat != null && seat.cancelSeat();
    }

    //  Count total seats
    public int getTotalSeats() {
        int count = 0;
        for (Seat[] row : seats) {
            count += row.length;
        }
        return count;
    }

    //  Count available seats
    // Assuming Seat class has public boolean isAvailable()
    public int getAvailableSeats() {
        int count = 0;
        for (Seat[] row : seats) {
            for (Seat seat : row) {
                if (seat.isAvailable()) count++;
            }
        }
        return count;
    }

    // Display layout
    // *** MODIFIED METHOD: [A] for Available, [X] for Booked ***
    public void displayLayout() {
        System.out.println("Screen: " + screenName);
        // Display Legend
        System.out.println("Legend: [A] = Available, [X] = Booked"); 
        for (int i = 0; i < seats.length; i++) {
            System.out.print("Row " + (i + 1) + ": ");
            for (Seat seat : seats[i]) {
                // Change [O] to [A]
                System.out.print(seat.isAvailable() ? "[A]" : "[X]"); 
            }
            System.out.println();
        }
    }

    //  Two-pass technique: find earliest available seat of a given type
    public Seat findFirstAvailableByType(Seat.SeatType type) {
        for (Seat[] row : seats) {
            for (Seat seat : row) {
                // Assuming Seat class has public Seat.SeatType getSeatType()
                if (seat.getSeatType() == type && seat.isAvailable()) {
                    return seat;
                }
            }
        }
        return null;
    }

    //  toString summary
    @Override
    public String toString() {
        return String.format("Screen %s (Total Seats: %d, Available: %d)",
            screenName, getTotalSeats(), getAvailableSeats());
    }

    // Getter
    public String getScreenName() {
        return screenName;
    }

    public Seat[][] getSeats() {
        return seats;
    }
}