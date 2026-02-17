public class Event implements Comparable<Event> {
    /* properties for setting the priority for the events */
    public static final int TRUCK_START = 0;
    public static final int TRUCK_AT_CROSSING = 1;
    public static final int TRUCK_CROSS = 2;
    public static final int TRUCK_END = 3;
    public static final int TRAIN_START_BLOCK = 4;
    public static final int TRAIN_END_BLOCK = 5;

    private int type;
    private double time;
    private Truck truck;
    private int[] trainBlock;

    /**
     * constructor for the event class for trucks
     * 
     * @param type  takes the type of event
     * @param time  take sthe times for trucks
     * @param truck takes the truck at current simulaton
     */
    public Event(int type, double time, Truck truck) {
        this.type = type;
        this.time = time;
        this.truck = truck;
    }

    /**
     * constructor for event for blocking the trains cross
     * 
     * @param type       takesth event type
     * @param time       tkes the time forevent
     * @param trainBlock takes the blocking time of crossing
     */
    public Event(int type, double time, int[] trainBlock) {
        this.type = type;
        this.time = time;
        this.trainBlock = trainBlock;
    }

    /**
     * method to gete the event type
     * 
     * @return int for event type
     */
    public int getType() {
        return type;
    }

    /**
     * method to get the time forevents
     * 
     * @return double value fo rtime
     */
    public double getTime() {
        return time;
    }

    /**
     * methid to getthe current truck
     * 
     * @return the truck
     */
    public Truck getTruck() {
        return truck;
    }

    /**
     * method get the tarin block array
     * 
     * @return the array for the schedule of bocked crossing
     */
    public int[] getTrainBlock() {
        return trainBlock;
    }

    @Override
    /**
     * method to compaer the currrent events for otherevenyt
     */
    public int compareTo(Event other) {/* creatd with help of chatgpt and Oracle documentation */
        // First compare by time
        int timeCompare = Double.compare(this.time, other.time);
        if (timeCompare != 0) {
            return timeCompare;
        }

        // Then by event type priority
        // Train events have priority over truck events
        if (this.type >= TRAIN_START_BLOCK && other.type < TRAIN_START_BLOCK) {
            return -1;
        }
        if (this.type < TRAIN_START_BLOCK && other.type >= TRAIN_START_BLOCK) {
            return 1;
        }

        // For truck events, arriving at crossing comes before crossing
        if (this.type == TRUCK_AT_CROSSING && other.type == TRUCK_CROSS) {
            return -1;
        }
        if (this.type == TRUCK_CROSS && other.type == TRUCK_AT_CROSSING) {
            return 1;
        }

        return 0;
    }
}
