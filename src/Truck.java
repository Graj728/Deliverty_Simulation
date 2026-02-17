public class Truck extends Vehicle {
    /* properties declaration for trucks */
    public static final double SPEED = 30.0;
    public static final double DISTANCE = 30000.0;
    public static final double DEPARTURE_INTERVAL = 15.0;
    public static final double CROSSING_DISTANCE = 27000.0;
    public static final double CROSSING_TIME = 1.0;
    private double crossingTime;
    private double waitingTime;

    /**
     * constructor for truck
     * 
     * @param id        takes the id of truck
     * @param startTime take the start time of trucks
     */
    public Truck(int id, double startTime) {
        super(id, startTime);
    }

    /**
     * method to set the deliverytime of each vehicle
     * 
     * @param time take delivery timeof double type
     */
    public void setDeliveryTime(double time) {
        this.deliveryTime = time;
    }

    /**
     * method to get the crossing time of truck for trains
     * 
     * @return crossingtime ofr each truck at blocking
     */
    public double getCrossingTime() {
        return crossingTime;
    }

    /**
     * method to set the waiting time for each vehicle
     * 
     * @param waitingTime returns the waiting time for each trucks
     * 
     */
    public void setWaitingTime(double waitingTime) {
        this.waitingTime = waitingTime;
    }

    /**
     * method to get get the waiting time of trucks
     * 
     * @return double of waiting time
     */
    public double getWaitingTime() {
        return waitingTime;
    }

    /**
     * method to calculate the deliverytime
     */
    @Override
    public void calculateDeliveryTime() {
        // This will be calculated by the simulation
    }
}
