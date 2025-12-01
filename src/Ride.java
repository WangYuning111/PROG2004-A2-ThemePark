// Ride.java
import java.util.*;
import java.io.*;

public class Ride implements RideInterface {
    private String rideName;
    private String rideType;
    private int maxRider;
    private int numOfCycles;
    private Employee rideOperator;
    private Queue<Visitor> waitingQueue;
    private LinkedList<Visitor> rideHistory;

    // Default constructor
    public Ride() {
        this.rideName = "";
        this.rideType = "";
        this.maxRider = 4; // Default capacity
        this.numOfCycles = 0;
        this.rideOperator = null;
        this.waitingQueue = new LinkedList<>();
        this.rideHistory = new LinkedList<>();
    }

    // Parameterized constructor
    public Ride(String rideName, String rideType, int maxRider, Employee rideOperator) {
        this.rideName = rideName;
        this.rideType = rideType;
        this.maxRider = maxRider;
        this.numOfCycles = 0;
        this.rideOperator = rideOperator;
        this.waitingQueue = new LinkedList<>();
        this.rideHistory = new LinkedList<>();
    }

    // Getters and setters
    public String getRideName() {
        return rideName;
    }

    public void setRideName(String rideName) {
        this.rideName = rideName;
    }

    public String getRideType() {
        return rideType;
    }

    public void setRideType(String rideType) {
        this.rideType = rideType;
    }

    public int getMaxRider() {
        return maxRider;
    }

    public void setMaxRider(int maxRider) {
        this.maxRider = maxRider;
    }

    public int getNumOfCycles() {
        return numOfCycles;
    }

    public void setNumOfCycles(int numOfCycles) {
        this.numOfCycles = numOfCycles;
    }

    public Employee getRideOperator() {
        return rideOperator;
    }

    public void setRideOperator(Employee rideOperator) {
        this.rideOperator = rideOperator;
    }

    public Queue<Visitor> getWaitingQueue() {
        return waitingQueue;
    }

    public LinkedList<Visitor> getRideHistory() {
        return rideHistory;
    }

    // Interface implementation - Queue management
    @Override
    public void addVisitorToQueue(Visitor visitor) {
        if (visitor != null) {
            waitingQueue.add(visitor);
            System.out.println("Visitor " + visitor.getName() + " added to the queue for " + rideName);
        } else {
            System.out.println("Error: Cannot add null visitor to queue.");
        }
    }

    @Override
    public void removeVisitorFromQueue() {
        if (!waitingQueue.isEmpty()) {
            Visitor removedVisitor = waitingQueue.poll();
            System.out.println("Visitor " + removedVisitor.getName() + " removed from the queue.");
        } else {
            System.out.println("Error: Queue is empty. No visitor to remove.");
        }
    }

    @Override
    public void printQueue() {
        if (waitingQueue.isEmpty()) {
            System.out.println("Waiting queue for " + rideName + " is empty.");
            return;
        }

        System.out.println("=== Waiting Queue for " + rideName + " ===");
        int position = 1;
        for (Visitor visitor : waitingQueue) {
            System.out.println(position + ". " + visitor);
            position++;
        }
        System.out.println("Total visitors in queue: " + waitingQueue.size());
    }

    // Interface implementation - Ride history management
    @Override
    public void addVisitorToHistory(Visitor visitor) {
        if (visitor != null) {
            rideHistory.add(visitor);
            System.out.println("Visitor " + visitor.getName() + " added to ride history.");
        } else {
            System.out.println("Error: Cannot add null visitor to history.");
        }
    }

    @Override
    public boolean checkVisitorFromHistory(Visitor visitor) {
        if (visitor != null) {
            boolean found = rideHistory.contains(visitor);
            System.out.println("Visitor " + visitor.getName() + " found in history: " + found);
            return found;
        }
        System.out.println("Error: Cannot check null visitor in history.");
        return false;
    }

    @Override
    public int numberOfVisitors() {
        int count = rideHistory.size();
        System.out.println("Number of visitors in ride history: " + count);
        return count;
    }

    @Override
    public void printRideHistory() {
        if (rideHistory.isEmpty()) {
            System.out.println("Ride history for " + rideName + " is empty.");
            return;
        }

        System.out.println("=== Ride History for " + rideName + " ===");
        Iterator<Visitor> iterator = rideHistory.iterator();
        int count = 1;
        while (iterator.hasNext()) {
            System.out.println(count + ". " + iterator.next());
            count++;
        }
        System.out.println("Total visitors in history: " + rideHistory.size());
    }

    // Sorting method using Comparator
    public void sortRideHistory() {
        if (rideHistory.isEmpty()) {
            System.out.println("No visitors in history to sort.");
            return;
        }

        Collections.sort(rideHistory, new VisitorComparator());
        System.out.println("Ride history sorted successfully.");
    }

    // Interface implementation - Ride operation
    @Override
    public void runOneCycle() {
        // Check if ride operator is assigned
        if (rideOperator == null) {
            System.out.println("Error: Cannot run ride. No operator assigned.");
            return;
        }

        // Check if there are visitors in the queue
        if (waitingQueue.isEmpty()) {
            System.out.println("Error: Cannot run ride. No visitors in the queue.");
            return;
        }

        System.out.println("=== Running " + rideName + " for cycle " + (numOfCycles + 1) + " ===");
        System.out.println("Operator: " + rideOperator.getName());

        int ridersThisCycle = Math.min(maxRider, waitingQueue.size());
        System.out.println("Taking " + ridersThisCycle + " visitors from the queue...");

        for (int i = 0; i < ridersThisCycle; i++) {
            if (!waitingQueue.isEmpty()) {
                Visitor currentVisitor = waitingQueue.poll();
                addVisitorToHistory(currentVisitor);
                System.out.println("Visitor " + currentVisitor.getName() + " has taken the ride.");
            }
        }

        numOfCycles++;
        System.out.println("Ride cycle completed successfully.");
        System.out.println("Visitors remaining in queue: " + waitingQueue.size());
    }

    // File export method
    public void exportRideHistory(String filename) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            for (Visitor visitor : rideHistory) {
                // Format: name,age,email,visitorId,ticketType,hasPremiumPass
                writer.println(visitor.getName() + "," +
                        visitor.getAge() + "," +
                        visitor.getEmail() + "," +
                        visitor.getVisitorId() + "," +
                        visitor.getTicketType() + "," +
                        visitor.hasPremiumPass());
            }
            System.out.println("Ride history exported successfully to " + filename);
        } catch (IOException e) {
            System.out.println("Error exporting ride history: " + e.getMessage());
        }
    }

    // File import method
    public void importRideHistory(String filename) {
        try (Scanner scanner = new Scanner(new File(filename))) {
            int importedCount = 0;
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] parts = line.split(",");

                if (parts.length == 6) {
                    String name = parts[0];
                    int age = Integer.parseInt(parts[1]);
                    String email = parts[2];
                    String visitorId = parts[3];
                    String ticketType = parts[4];
                    boolean hasPremiumPass = Boolean.parseBoolean(parts[5]);

                    Visitor visitor = new Visitor(name, age, email, visitorId, ticketType, hasPremiumPass);
                    rideHistory.add(visitor);
                    importedCount++;
                }
            }
            System.out.println("Successfully imported " + importedCount + " visitors from " + filename);
        } catch (FileNotFoundException e) {
            System.out.println("Error: File not found - " + filename);
        } catch (Exception e) {
            System.out.println("Error importing ride history: " + e.getMessage());
        }
    }

    @Override
    public String toString() {
        return "Ride: " + rideName + ", Type: " + rideType + ", Max Riders: " + maxRider +
                ", Cycles Run: " + numOfCycles + ", Operator: " +
                (rideOperator != null ? rideOperator.getName() : "None");
    }
}