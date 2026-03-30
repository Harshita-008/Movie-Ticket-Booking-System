import java.util.*;

class AdminService {

    public boolean addShow(List<Show> shows, Show newShow) {

        for (Show s : shows) {
            if (s.startTime == newShow.startTime) {
                System.out.println("Time clash! Cannot add show.");
                return false;
            }
        }

        shows.add(newShow);
        System.out.println("Show added successfully");
        return true;
    }
}