public class Drone extends Vehicle {
    private static final double SPEED = 500.0; // units per minute
    private static final double DISTANCE = 30000.0; // units
    public static final double TAKEOFF_INTERVAL = 3.0; // minutes

    /**
     * constructor for drone class
     * 
     * @param id        takes the drone id
     * @param startTime takes the start time for each drone
     */
    public Drone(int id, double startTime) {
        super(id, startTime);
        calculateDeliveryTime();
    }

    @Override
    public void calculateDeliveryTime() {
        
        double tripTime = DISTANCE / SPEED;
        
        deliveryTime = startTime + tripTime;
    }
}