import java.util.*;

class SeatLockService {
    private final Map<ShowSeat, Long> locks = new HashMap<>();
    private final long LOCK_TIME = 5000; // 5 sec

    public synchronized boolean lockSeats(List<ShowSeat> seats, User user) {
        long now = System.currentTimeMillis();

        for (ShowSeat s : seats) {
            if (s.status == SeatStatus.BOOKED) return false;

            if (s.status == SeatStatus.LOCKED) {
                long lockTime = locks.get(s);
                if (now - lockTime < LOCK_TIME) {
                    return false;
                }
            }
        }

        for (ShowSeat s : seats) {
            s.status = SeatStatus.LOCKED;
            s.lockedBy = user;
            locks.put(s, now);
        }

        return true;
    }

    public synchronized void unlockSeats(List<ShowSeat> seats) {
        for (ShowSeat s : seats) {
            s.status = SeatStatus.AVAILABLE;
            locks.remove(s);
        }
    }

    public synchronized void confirmSeats(List<ShowSeat> seats) {
        for (ShowSeat s : seats) {
            s.status = SeatStatus.BOOKED;
            locks.remove(s);
        }
    }
}