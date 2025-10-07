public class CityCinema {

    private String cityName;
    private Cinema[] cinemas;
    private int size;
    private static final int INITIAL_CAPACITY = 5;

    public CityCinema(String cityName) {
        this.cityName = cityName;
        this.cinemas = new Cinema[INITIAL_CAPACITY];
        this.size = 0;
    }

    public void addCinema(Cinema cinema) {
        if (size == cinemas.length) {
            grow();
        }
        cinemas[size] = cinema;
        size++;
    }

    public boolean removeCinema(String cinemaName) {
        for (int i = 0; i < size; i++) {
            if (cinemas[i].getName().equals(cinemaName)) {
                for (int j = i; j < size - 1; j++) {
                    cinemas[j] = cinemas[j + 1];
                }
                cinemas[size - 1] = null;
                size--;
                return true;
            }
        }
        return false;
    }

    private void grow() {
        Cinema[] newCinemas = new Cinema[cinemas.length * 2];
        for (int i = 0; i < size; i++) {
            newCinemas[i] = cinemas[i];
        }
        cinemas = newCinemas;
    }

    public String getCityName() {
        return cityName;
    }

    public int getSize() {
        return size;
    }

    public Cinema findCinemaByName(String cinemaName) {
        for (int i = 0; i < size; i++) {
            if (cinemas[i].getName().equals(cinemaName)) {
                return cinemas[i];
            }
        }
        return null;
    }

    public Cinema findCinemaByIndex(int index) {
        if (index >= 0 && index < size) {
            return cinemas[index];
        }
        return null;
    }

    public boolean bookSeat(String cinemaName, String screenName, String seatId) {
        Cinema cinema = findCinemaByName(cinemaName);
        if (cinema != null) {
            return cinema.bookSeat(screenName, seatId);
        }
        return false;
    }

    public boolean bookSeat(int cinemaIndex, String screenName, String seatId) {
        Cinema cinema = findCinemaByIndex(cinemaIndex);
        if (cinema != null) {
            return cinema.bookSeat(screenName, seatId);
        }
        return false;
    }

    public boolean cancelBooking(String cinemaName, String screenName, String seatId) {
        Cinema cinema = findCinemaByName(cinemaName);
        if (cinema != null) {
            return cinema.cancelSeat(screenName, seatId);
        }
        return false;
    }

    public boolean cancelBooking(int cinemaIndex, String screenName, String seatId) {
        Cinema cinema = findCinemaByIndex(cinemaIndex);
        if (cinema != null) {
            return cinema.cancelSeat(screenName, seatId);
        }
        return false;
    }

    public int getTotalSeats() {
        int total = 0;
        for (int i = 0; i < size; i++) {
            total += cinemas[i].getTotalSeats();
        }
        return total;
    }

    public int getAvailableSeats() {
        int available = 0;
        for (int i = 0; i < size; i++) {
            available += cinemas[i].getAvailableSeats();
        }
        return available;
    }

    public int countSeatsByType(Seat.SeatType type) {
        int count = 0;
        for (int i = 0; i < size; i++) {
            count += cinemas[i].countSeatsByType(type);
        }
        return count;
    }

    public int countAvailableSeatsByType(Seat.SeatType type) {
        int count = 0;
        for (int i = 0; i < size; i++) {
            count += cinemas[i].countAvailableSeatsByType(type);
        }
        return count;
    }

    public String findFirstAvailableVIPSeat() {
        for (int i = 0; i < size; i++) {
            Cinema cinema = cinemas[i];
            Screen[] screens = cinema.getScreens();
            for (int j = 0; j < screens.length; j++) {
                Screen screen = screens[j];
                Seat seat = screen.findFirstAvailableByType(Seat.SeatType.VIP);
                if (seat != null) {
                    return cinema.getName() + " > " +
                           screen.getScreenName() + " > Seat " +
                           seat.getSeatId() + " (" +
                           seat.getSeatType() + ", " +
                           String.format("%.2f", seat.getPrice()) + " PKR)";
                }
            }
        }
        return "No available VIP seats found";
    }

    public Cinema[] getAllCinemas() {
        Cinema[] result = new Cinema[size];
        for (int i = 0; i < size; i++) {
            result[i] = cinemas[i];
        }
        return result;
    }

    public void printAllLayouts() {
        System.out.println("\nCITY: " + cityName + " | All Cinema Layouts");
        for (int i = 0; i < size; i++) {
            cinemas[i].printAllLayouts();
        }
    }

    public void printSummary() {
        System.out.println("\n========================================");
        System.out.println("City Cinema Summary: " + cityName.toUpperCase());
        System.out.println("========================================");
        System.out.println("Number of Cinemas: " + size);
        System.out.println("Total Seats: " + getTotalSeats());
        System.out.println("Available Seats: " + getAvailableSeats());
        System.out.println("\nCinemas:");
        for (int i = 0; i < size; i++) {
            System.out.println("  " + (i + 1) + ". " + cinemas[i].toString());
        }
        System.out.println("\nBreakdown by Type:");
        for (Seat.SeatType type : Seat.SeatType.values()) {
            System.out.printf("  %s: %d total, %d available\n",
                type, countSeatsByType(type), countAvailableSeatsByType(type));
        }
    }

    public String toString() {
        return String.format("CityCinema %s (Cinemas: %d, Total Seats: %d, Available: %d)",
            cityName, size, getTotalSeats(), getAvailableSeats());
    }

    public static CityCinema createPreloadedCity(String cityName, String[] cinemaNames, int screensPerCinema) {
        CityCinema city = new CityCinema(cityName);
        for (String cinemaName : cinemaNames) {
            Cinema cinema = new Cinema(cinemaName, screensPerCinema);
            for (int i = 0; i < screensPerCinema; i++) {
                cinema.addScreen("Screen-" + (i + 1));
            }
            city.addCinema(cinema);
        }
        return city;
    }
}