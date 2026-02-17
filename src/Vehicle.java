public abstract class Vehicle {
    protected int id;
    protected double startTime;
    protected double deliveryTime;

    /**
     * constructor for vehicle class
     * 
     * @param id        take the id of the vehicle
     * @param startTime takes the start time
     */
    public Vehicle(int id, double startTime) {
        this.id = id;
        this.startTime = startTime;
    }

    /**
     * method to calculate delivery time
     */
    public abstract void calculateDeliveryTime();

    /**
     * method to gt the dekivery time of vehicle
     * 
     * @return a double value for delivery time
     */
    public double getDeliveryTime() {
        return deliveryTime;
    }

    /**
     * method to get the start time for vehicle
     * 
     * @return the start time for each vehicle of doble type
     */
    public double getStartTime() {
        return startTime;
    }

    /**
     * methid to get the id of the veicle
     * 
     * @return id of each vehicle in numeric order of double type
     */
    public int getId() {
        return id;
    }
}

// this is an abstract class for the trucks and drones