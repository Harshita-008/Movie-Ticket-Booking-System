import java.util.*;

public class Main {
    public static void main(String[] args) {

        // Seats
        Seat s1 = new Seat("S1", SeatType.GOLD, 200);
        Seat s2 = new Seat("S2", SeatType.GOLD, 200);

        ShowSeat ss1 = new ShowSeat(s1);
        ShowSeat ss2 = new ShowSeat(s2);

        List<ShowSeat> seats = Arrays.asList(ss1, ss2);

        // Movie
        Movie movie = new Movie("M1", "Avengers");

        // Pricing Strategy
        IPricingStrategy pricing = new DemandPricingStrategy();

        // Show
        Show show = new Show("SH1", movie, seats, System.currentTimeMillis(), pricing);

        // Services
        SeatLockService lockService = new SeatLockService();
        BookingService bookingService = new BookingService(lockService);

        // Users
        Customer user1 = new Customer("U1", "Adam");
        Customer user2 = new Customer("U2", "Aryan");

        // User1 booking
        Booking b1 = bookingService.createBooking(user1, show, Arrays.asList(ss1));

        // User2 tries same seat (should fail)
        Booking b2 = bookingService.createBooking(user2, show, Arrays.asList(ss1));

        // Payment
        if (b1 != null) {
            bookingService.confirmBooking(b1, new UpiPayment());
        }

        // Try again after booking
        Booking b3 = bookingService.createBooking(user2, show, Arrays.asList(ss1));

        // Admin test (no overlap)
        AdminService adminService = new AdminService();
        List<Show> shows = new ArrayList<>();

        adminService.addShow(shows, show);

        // Same time show (should fail)
        Show show2 = new Show("SH2", movie, seats, show.startTime, pricing);

        adminService.addShow(shows, show2);
    }
}