public class Cinema {

    private String cinemaName;
    private Screen[] screens;
    private int screenCount;

    public Cinema(String cinemaName, int maxScreens) {
        this.cinemaName = cinemaName;
        this.screens = new Screen[maxScreens];
        this.screenCount = 0;
    }

    public boolean addScreen(String screenName) {
        if (screenCount < screens.length) {
            screens[screenCount] = new Screen(screenName);
            screenCount++;
            return true;
        }
        return false;
    }

    public Screen getScreen(int index) {
        if (index >= 0 && index < screenCount) {
            return screens[index];
        }
        return null;
    }

    public Screen findScreenByName(String name) {
        for (int i = 0; i < screenCount; i++) {
            if (screens[i].getScreenName().equalsIgnoreCase(name)) {
                return screens[i];
            }
        }
        return null;
    }

    public boolean bookSeat(String screenName, String seatId) {
        Screen screen = findScreenByName(screenName);
        if (screen != null) {
            return screen.bookSeatById(seatId);
        }
        return false;
    }

    public boolean cancelSeat(String screenName, String seatId) {
        Screen screen = findScreenByName(screenName);
        if (screen != null) {
            return screen.cancelSeatById(seatId);
        }
        return false;
    }

    public int getTotalSeats() {
        int total = 0;
        for (int i = 0; i < screenCount; i++) {
            total += screens[i].getTotalSeats();
        }
        return total;
    }

    public int getAvailableSeats() {
        int available = 0;
        for (int i = 0; i < screenCount; i++) {
            available += screens[i].getAvailableSeats();
        }
        return available;
    }

    public int countSeatsByType(Seat.SeatType type) {
        int count = 0;
        for (int i = 0; i < screenCount; i++) {
            Seat[][] seatGrid = screens[i].getSeats();
            for (int j = 0; j < seatGrid.length; j++) {
                for (int k = 0; k < seatGrid[j].length; k++) {
                    if (seatGrid[j][k].getSeatType() == type) {
                        count++;
                    }
                }
            }
        }
        return count;
    }

    public int countAvailableSeatsByType(Seat.SeatType type) {
        int count = 0;
        for (int i = 0; i < screenCount; i++) {
            Seat[][] seatGrid = screens[i].getSeats();
            for (int j = 0; j < seatGrid.length; j++) {
                for (int k = 0; k < seatGrid[j].length; k++) {
                    if (seatGrid[j][k].getSeatType() == type && seatGrid[j][k].isAvailable()) {
                        count++;
                    }
                }
            }
        }
        return count;
    }

    public void printAllLayouts() {
        System.out.println("Cinema: " + cinemaName);
        for (int i = 0; i < screenCount; i++) {
            screens[i].displayLayout();
        }
    }

    public String getName() {
        return cinemaName;
    }

    public Screen[] getScreens() {
        return screens;
    }

    public String toString() {
        return "Cinema " + cinemaName + " (Screens: " + screenCount +
               ", Total Seats: " + getTotalSeats() +
               ", Available: " + getAvailableSeats() + ")";
    }
}