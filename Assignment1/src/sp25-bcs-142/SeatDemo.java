public class SeatDemo {
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("         SEAT CLASS DEMONSTRATION");
        System.out.println("========================================\n");

        // Create seats of different types
        Seat regularSeat = new Seat("R-001", Seat.SeatType.REGULAR, 500, true);
        Seat premiumSeat = new Seat("P-002", Seat.SeatType.PREMIUM, 750, true);
        Seat vipSeat = new Seat("V-003", Seat.SeatType.VIP, 1000, true);
        Seat reclinerSeat = new Seat("RC-004", Seat.SeatType.RECLINER, 1200, true);

        // Print initial state
        System.out.println("Initial Seat States:");
        System.out.println(regularSeat.toString());
        System.out.println(premiumSeat.toString());
        System.out.println(vipSeat.toString());
        System.out.println(reclinerSeat.toString());

        // Verify availability by default
        System.out.println("\nAvailability Check:");
        System.out.println("Regular Seat Available: " + regularSeat.isAvailable());
        System.out.println("Premium Seat Available: " + premiumSeat.isAvailable());
        System.out.println("VIP Seat Available: " + vipSeat.isAvailable());
        System.out.println("Recliner Seat Available: " + reclinerSeat.isAvailable());

        // Book some seats
        System.out.println("\nBooking Seats:");
        regularSeat.bookSeat();
        vipSeat.bookSeat();

        // Try booking already booked seat
        System.out.println("\nAttempting to Book VIP Seat Again:");
        vipSeat.bookSeat();

        // Cancel a booking
        System.out.println("\nCancelling VIP Seat:");
        vipSeat.cancelSeat();

        // Adjust price of a seat
        System.out.println("\nAdjusting Price of Recliner Seat:");
        reclinerSeat.setPrice(1350);
        System.out.println("Updated Recliner Seat: " + reclinerSeat.toString());

        // Final state of all seats
        System.out.println("\nFinal Seat States:");
        System.out.println(regularSeat.toString());
        System.out.println(premiumSeat.toString());
        System.out.println(vipSeat.toString());
        System.out.println(reclinerSeat.toString());

        System.out.println("\n========================================");
        System.out.println("       SEAT DEMO COMPLETE");
        System.out.println("========================================");
    }
}