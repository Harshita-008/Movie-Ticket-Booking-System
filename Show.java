import java.util.*;

class Show {
    String showId;
    Movie movie;
    List<ShowSeat> showSeats;
    long startTime;
    IPricingStrategy pricingStrategy;

    public Show(String id, Movie movie, List<ShowSeat> seats, long startTime, IPricingStrategy strategy) {
        this.showId = id;
        this.movie = movie;
        this.showSeats = seats;
        this.startTime = startTime;
        this.pricingStrategy = strategy;

        // calculate prices
        for (ShowSeat ss : showSeats) {
            ss.price = pricingStrategy.calculatePrice(ss.seat, this);
        }
    }
}