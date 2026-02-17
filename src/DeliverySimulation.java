import java.util.*;

public class DeliverySimulation {
    private double percentByDrone;
    private int totalPackages;
    private TrainSchedule trainSchedule;
    private PriorityQueue<Event> eventQueue;
    private Queue<Truck> crossingQueue = new LinkedList<>();
    private List<Truck> trucks;
    private List<Drone> drones;
    private List<String> eventLogs;
    private boolean isCrossingBlocked;
    private double currentTime;
    private double totalDroneTime;
    private double totalTruckTime;

    /**
     * constructor for delivery simulation
     * 
     * @param percentByDrone    take sthe percentage of delivery by drone
     * @param totalPackages     takes the total numebr of packages
     * @param trainScheduleFile takes the train schedulefile
     */
    public DeliverySimulation(double percentByDrone, int totalPackages, String trainScheduleFile) {
        this.percentByDrone = percentByDrone;
        this.totalPackages = totalPackages;
        this.trainSchedule = new TrainSchedule(trainScheduleFile);
        this.eventQueue = new PriorityQueue<>();
        this.crossingQueue = new LinkedList<Truck>();
        this.trucks = new ArrayList<>();
        this.drones = new ArrayList<>();
        this.eventLogs = new ArrayList<>();
        this.isCrossingBlocked = false;
        this.currentTime = 0.0;

        initVehicles();// calls the init vehicle method
        schedulEvents(); // calls the respective method
    }

    /**
     * method to iniate the vehicle for delivery
     */
    private void initVehicles() {
        int dronePackages = (int) Math.round(totalPackages * percentByDrone);/* craeted with chatgpt */
        int truckPackages = totalPackages - dronePackages;
        int numTrucks = (int) Math.ceil(truckPackages / 10.0);

        // Create drones
        for (int i = 0; i < dronePackages; i++) {
            double startTime = i * Drone.TAKEOFF_INTERVAL;
            drones.add(new Drone(i, startTime));
        }

        // Create trucks
        for (int i = 0; i < numTrucks; i++) {
            double startTime = i * Truck.DEPARTURE_INTERVAL;
            trucks.add(new Truck(i, startTime));
        }
    }

    /**
     * method to schedule the events for each actions
     */
    private void schedulEvents() {/* created with oracle documentation and AI */
        // Schedule truck start events
        for (Truck truck : trucks) {
            eventQueue.add(new Event(Event.TRUCK_START, truck.getStartTime(), truck));

            // Calculate when truck will arrive at crossing
            double distanceToCrossing = Truck.CROSSING_DISTANCE;
            double timeToCrossing = distanceToCrossing / Truck.SPEED;
            double arrivalTime = truck.getStartTime() + timeToCrossing;
            eventQueue.add(new Event(Event.TRUCK_AT_CROSSING, arrivalTime, truck));
        }

        // Schedule train events
        for (int[] block : trainSchedule.getSchedule()) {
            eventQueue.add(new Event(Event.TRAIN_START_BLOCK, block[0], block));
            eventQueue.add(new Event(Event.TRAIN_END_BLOCK, block[1], block));
        }
    }

    /**
     * method that runs the simulation for each percentage of package by drone and
     * created with help of Ai
     */
    public void runSimulation() {
        while (!eventQueue.isEmpty()) {
            Event event = eventQueue.poll();
            currentTime = event.getTime();

            switch (event.getType()) {
                case Event.TRUCK_START:
                    manageStartTruck(event.getTruck());
                    break;
                case Event.TRUCK_AT_CROSSING:
                    manageCrossTruck(event.getTruck());
                    break;
                case Event.TRUCK_CROSS:
                    manageTruckCrossing(event.getTruck());
                    break;
                case Event.TRUCK_END:
                    manageTruckEnd(event.getTruck());
                    break;
                case Event.TRAIN_START_BLOCK:
                    manageCrossBlock(event.getTrainBlock());
                    break;
                case Event.TRAIN_END_BLOCK:
                    manageTrainBlockEnd(event.getTrainBlock());
                    break;
            }
        }

        // Calculate drone delivery times
        for (Drone drone : drones) {
            totalDroneTime = Math.max(totalDroneTime, drone.getDeliveryTime());
        }
    }

    /**
     * this method manages the start event for trusk
     * 
     * @param truck takes the truck for respective start event
     */
    private void manageStartTruck(Truck truck) {
        eventLogs.add(String.format("%.1f: TRUCK #%d starts delivery", currentTime, truck.getId()));
    }

    /**
     * method to mange the trucks at crossing
     * 
     * @param truck takes truck object
     */
    private void manageCrossTruck(Truck truck) {
        if (isCrossingBlocked || !crossingQueue.isEmpty()) {
            // Crossing is blocked or there are trucks waiting
            crossingQueue.add(truck);
            eventLogs.add(String.format("%.1f: TRUCK #%d waits at crossing", currentTime, truck.getId()));
            truck.setWaitingTime(currentTime);
        } else {
            // Can cross immediately
            eventQueue.add(new Event(Event.TRUCK_CROSS, currentTime + Truck.CROSSING_TIME, truck));
            eventLogs.add(String.format("%.1f: TRUCK #%d crosses crossing", currentTime, truck.getId()));
        }
    }

    /**
     * methid to manage the the trcuks crossing the track
     * 
     * @param truck takes truck as aobject
     */
    private void manageTruckCrossing(Truck truck) {
        // Calculate remaining distance and time
        double remainingDistance = Truck.DISTANCE - Truck.CROSSING_DISTANCE;
        double remainingTime = remainingDistance / Truck.SPEED;
        double endTime = currentTime + remainingTime;

        truck.setDeliveryTime(endTime);
        eventQueue.add(new Event(Event.TRUCK_END, endTime, truck));

        // If there are trucks waiting, schedule the next one to cross and created with
        // AI
        if (!crossingQueue.isEmpty() && !isCrossingBlocked) {
            Truck nextTruck = crossingQueue.poll();
            eventQueue.add(new Event(Event.TRUCK_CROSS, currentTime + Truck.CROSSING_TIME, nextTruck));
            eventLogs.add(String.format("%.1f: TRUCK #%d crosses crossing", currentTime, nextTruck.getId()));
        }
    }

    /**
     * method to mange the completion of delivery
     * 
     * @param truck takes truck
     */
    private void manageTruckEnd(Truck truck) {
        eventLogs.add(String.format("%.1f: TRUCK #%d completes delivery", currentTime, truck.getId()));
        totalTruckTime = Math.max(totalTruckTime, truck.getDeliveryTime());
    }

    /**
     * method to check if the crossing is blocked
     * 
     * @param block takes the array of blocked time
     */
    private void manageCrossBlock(int[] block) {
        isCrossingBlocked = true;
        eventLogs.add(String.format("%.1f: TRAIN starts blocking crossing", currentTime));
    }

    /**
     * method to check if the crossing is unblocked
     * 
     * @param block takes the array of blocked time
     */
    private void manageTrainBlockEnd(int[] block) {
        isCrossingBlocked = false;
        eventLogs.add(String.format("%.1f: TRAIN stops blocking crossing", currentTime));

        // If there are trucks waiting, schedule the first one to cross
        if (!crossingQueue.isEmpty()) {
            Truck nextTruck = crossingQueue.poll();
            eventQueue.add(new Event(Event.TRUCK_CROSS, currentTime + Truck.CROSSING_TIME, nextTruck));
            eventLogs.add(String.format("%.1f: TRUCK #%d crosses crossing", currentTime + Truck.CROSSING_TIME,
                    nextTruck.getId()));
        }
    }

    /**
     * method to print thenumber of vehicle
     */
    public void printVehicleCount() {
        System.out.println("\nThere will be ");
        System.out.printf(" - %d drones %n", drones.size());
        System.out.printf(" - %d trucks %n", trucks.size());
    }

    /**
     * method to print the train schedule
     */
    public void printTrainSchedule() {
        System.out.println("\n  Train Schedule:");
        for (int[] block : trainSchedule.getSchedule()) {
            System.out.printf("  %.1f - %.1f minutes%n", (double) block[0], (double) block[1]);
        }
    }

    /**
     * method to print the trcuk logs
     * 
     * @param a takes the delivery simulation object
     */
    public void printTrucklogs(DeliverySimulation a) {
        System.out.println("\n");
        for (String log : a.getEventLogs()) {
            System.out.println("  " + log);
        }
    }

    double totalTruckTimeCalc = 0;

    /**
     * method to pringt the trcuk stats
     */
    public void printTruckStatistics() {
        System.out.println("\n STATS");
        for (Truck truck : trucks) {
            System.out.printf("  Truck #%d total trip time: %.1f minutes%n", truck.getId(), truck.getDeliveryTime());
            totalTruckTimeCalc += truck.getDeliveryTime();
        }
    }

    /**
     * method to print the truck times stats
     */
    public void printTruckTime() {
        double avgTruckTime;
        if (trucks.size() > 0) {
            avgTruckTime = totalTruckTimeCalc / trucks.size();
        } else {
            avgTruckTime = 0;
        }
        System.out.printf("\n  TRUCK AVG TRIP TIME:  %.1f minutes%n", avgTruckTime);
        System.out.printf("  TRUCK TOTAL TIME: %.1f minutes%n", totalTruckTime);

    }

    /**
     * method to print the drone time stats
     */
    public void printDroneTime() {
        double droneTime;
        if (drones.size() > 0) {
            droneTime = drones.get(0).getDeliveryTime();
        } else {
            droneTime = 0;
        }
        System.out.printf("\n  DRONE TRIP TIME: %.1f", droneTime);
        System.out.printf("\n  DRONE TOTAL TRIP TIME: %.1f minutes%n", totalDroneTime);
    }

    /* method to print the best time stats */
    public void printBestTime() {
        double totalTime;
        if (totalTruckTime > totalDroneTime) {
            totalTime = totalTruckTime;
        } else {
            totalTime = totalDroneTime;
        }
        System.out.printf("\n  TOTAL TIME: %.1f minutes%n", totalTime);
    }

    /**
     * method to get the event logs
     * 
     * @return a list of string
     */
    public List<String> getEventLogs() {
        return eventLogs;
    }

    /**
     * method to gget the total delivery time
     * 
     * @return the bset delivery time by comparing th edrone and trucks
     */
    public double getTotalTime() {
        return Math.max(totalTruckTime, totalDroneTime);
    }
}
