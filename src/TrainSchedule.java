import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class TrainSchedule {
    private List<int[]> schedule;

    /**
     * constructor for TrainSchedule
     * 
     * @param filename take sthe trainSchedule file
     */
    public TrainSchedule(String filename) {
        schedule = new ArrayList<>();
        loadSchedule(filename);
    }

    /**
     * method to load the schedule to the list
     * 
     * @param filename take sthe train Schedule
     */
    private void loadSchedule(String filename) {
        try (Scanner scanner = new Scanner(new File(filename))) {
            while (scanner.hasNextInt()) {
                int start = scanner.nextInt();
                int duration = scanner.nextInt();
                schedule.add(new int[] { start, start + duration });
            }
        } catch (FileNotFoundException e) {
            System.err.println("Error loading train schedule: " + e.getMessage());
        }
    }

    /**
     * method to get the Schedule list
     * 
     * @return the train Schedule of list type
     * 
     */
    public List<int[]> getSchedule() {
        return schedule;
    }

    /**
     * method to check if the crossing is blocked or not
     * 
     * @param time take sthe time from the Schedule file
     * @return boolean value for blocking
     */
    public boolean isBlocked(double time) {
        for (int[] interval : schedule) {
            if (time >= interval[0] && time < interval[1]) {
                return true;
            }
        }
        return false;
    }
}
