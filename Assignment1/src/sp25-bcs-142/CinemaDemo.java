// SP25-BCS-142

public class CinemaDemo {
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("  PAKISTAN CINEMA MANAGEMENT SYSTEM");
        System.out.println("========================================\n");

        // Create Karachi cinemas with preloaded screens
        String[] karachiCinemas = {"Atrium Saddar", "Nueplex DHA"};
        CityCinema karachi = CityCinema.createPreloadedCity("Karachi", karachiCinemas, 3);

        // Create Lahore cinemas with preloaded screens
        String[] lahoreCinemas = {"CineStar Township", "CineStar Gulberg"};
        CityCinema lahore = CityCinema.createPreloadedCity("Lahore", lahoreCinemas, 3);

        // Create Islamabad cinemas with preloaded screens
        String[] islamabadCinemas = {"Centaurus Megaplex"};
        CityCinema islamabad = CityCinema.createPreloadedCity("Islamabad", islamabadCinemas, 4);

        // Print initial layouts for all cities
        System.out.println("\n========================================");
        System.out.println("    INITIAL CINEMA LAYOUTS");
        System.out.println("========================================");
        karachi.printAllLayouts();
        lahore.printAllLayouts();
        islamabad.printAllLayouts();

        // Simulate booking workflow
        System.out.println("\n\n========================================");
        System.out.println("      BOOKING WORKFLOW SIMULATION");
        System.out.println("========================================\n");

        // Book seat 3-007 in Karachi at Atrium Saddar on Screen-1
        System.out.println("=== Booking Seat 3-007 in Karachi > Atrium Saddar > Screen-1 ===");
        boolean booking1 = karachi.bookSeat("Atrium Saddar", "Screen-1", "3-007");
        if (booking1) {
            System.out.println("Successfully booked seat 3-007");
        } else {
            System.out.println("Failed to book seat 3-007");
        }

        // Attempt to book the same seat again
        System.out.println("\n=== Attempting to Book Same Seat Again ===");
        boolean booking2 = karachi.bookSeat("Atrium Saddar", "Screen-1", "3-007");
        if (!booking2) {
            System.out.println("Cannot book seat 3-007 - already booked (Expected behavior)");
        } else {
            System.out.println("Booked seat 3-007 (This should not happen!)");
        }

        // Print layout after booking
        System.out.println("\n=== Karachi > Atrium Saddar > Screen-1 Layout After Booking ===");
        Cinema atriumSaddar = karachi.findCinemaByName("Atrium Saddar");
        if (atriumSaddar != null) {
            Screen screen1 = atriumSaddar.findScreenByName("Screen-1");
            if (screen1 != null) {
                screen1.displayLayout();
            }
        }

        // Cancel the booking
        System.out.println("\n=== Cancelling Booking for Seat 3-007 ===");
        boolean cancellation = karachi.cancelBooking("Atrium Saddar", "Screen-1", "3-007");
        if (cancellation) {
            System.out.println("Successfully cancelled booking for seat 3-007");
        } else {
            System.out.println("Failed to cancel booking");
        }

        // Print layout after cancellation
        System.out.println("\n=== Karachi > Atrium Saddar > Screen-1 Layout After Cancellation ===");
        if (atriumSaddar != null) {
            Screen screen1 = atriumSaddar.findScreenByName("Screen-1");
            if (screen1 != null) {
                screen1.displayLayout();
            }
        }

        // Search for first available VIP seat in Lahore
        System.out.println("\n\n========================================");
        System.out.println("      VIP SEAT SEARCH IN LAHORE");
        System.out.println("========================================");
        String vipSeat = lahore.findFirstAvailableVIPSeat();
        System.out.println("First available VIP seat: " + vipSeat);

        // Print summaries
        System.out.println("\n\n========================================");
        System.out.println("         CITY SUMMARIES");
        System.out.println("========================================");
        karachi.printSummary();
        lahore.printSummary();
        islamabad.printSummary();

        // Final statistics
        System.out.println("\n\n========================================");
        System.out.println("      FINAL STATISTICS");
        System.out.println("========================================");
        System.out.println("\nKarachi: " + karachi);
        System.out.println("Lahore:  " + lahore);
        System.out.println("Islamabad: " + islamabad);

        int totalSeats = karachi.getTotalSeats() + lahore.getTotalSeats() + islamabad.getTotalSeats();
        int totalAvailable = karachi.getAvailableSeats() + lahore.getAvailableSeats() + islamabad.getAvailableSeats();

        System.out.println("\nTotal Seats Across All Cities: " + totalSeats);
        System.out.println("Total Available Seats: " + totalAvailable);
        System.out.println("Total Booked Seats: " + (totalSeats - totalAvailable));

        System.out.println("\n========================================");
        System.out.println("    DEMONSTRATION COMPLETE");
        System.out.println("========================================");
    }
}