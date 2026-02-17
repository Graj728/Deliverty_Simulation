public class Main {
    public static void main(String[] args) {
        int totalPackages = 1500;
        String trainScheduleFile = "train_schedule.txt";

        double bestPercent = 0;
        double bestTime = Double.MAX_VALUE;
        DeliverySimulation bestSimulation = null;

        // Test drone percentages from 0% to 100% in 5% increments
        for (double percent = 0.0; percent <= 1.0; percent += 0.05) {
            DeliverySimulation sim = new DeliverySimulation(percent, totalPackages, trainScheduleFile);
            sim.runSimulation();

            double currentTime = sim.getTotalTime();
            if (currentTime < bestTime) {
                bestTime = currentTime;
                bestPercent = percent;
                bestSimulation = sim;
            }

        }

        // Print results for the best percentage
        System.out.println("\n=== OPTIMAL SOLUTION ===");
        System.out.printf("With %.0f%% drones and %d packages", bestPercent * 100, totalPackages);

        bestSimulation.printVehicleCount();
        bestSimulation.printTrainSchedule();
        bestSimulation.printTrucklogs(bestSimulation);
        bestSimulation.printTruckStatistics();
        bestSimulation.printTruckTime();
        bestSimulation.printDroneTime();
        bestSimulation.printBestTime();
        // bestSimulation.printStatistics();
    }
}
