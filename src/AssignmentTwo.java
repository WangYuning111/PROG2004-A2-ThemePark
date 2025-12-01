import java.util.*;

public class AssignmentTwo {
    public static void main(String[] args) {
        AssignmentTwo assignment = new AssignmentTwo();

        System.out.println("=== YUNING WANG A2 Demonstration ===");
        System.out.println();

        assignment.partThree();
        System.out.println();

        assignment.partFourA();
        System.out.println();

        assignment.partFourB();
        System.out.println();

        assignment.partFive();
        System.out.println();

        assignment.partSix();
        System.out.println();

        assignment.partSeven();
    }

    public void partThree() {
        System.out.println("=== Part 3: Queue Management ===");

        // Create ride operator
        Employee operator = new Employee("John Smith", 28, "john@park.com", "EMP001", "Operator", 45000);
        Ride coaster = new Ride("Thunder Coaster", "Roller Coaster", 6, operator);

        // Create visitors and add to queue
        Visitor v1 = new Visitor("Alice", 25, "alice@email.com", "V001", "Standard", false);
        Visitor v2 = new Visitor("Bob", 30, "bob@email.com", "V002", "Premium", true);
        Visitor v3 = new Visitor("Carol", 22, "carol@email.com", "V003", "Standard", false);

        coaster.addVisitorToQueue(v1);
        coaster.addVisitorToQueue(v2);
        coaster.addVisitorToQueue(v3);

        coaster.printQueue();
        coaster.removeVisitorFromQueue();
        coaster.printQueue();
    }

    public void partFourA() {
        System.out.println("=== Part 4A: Ride History Management ===");

        Ride waterRide = new Ride("Splash Mountain", "Water Ride", 8, null);

        Visitor v1 = new Visitor("David", 35, "david@email.com", "V004", "Standard", false);
        Visitor v2 = new Visitor("Eva", 28, "eva@email.com", "V005", "Premium", true);

        waterRide.addVisitorToHistory(v1);
        waterRide.addVisitorToHistory(v2);

        waterRide.checkVisitorFromHistory(v1);
        waterRide.numberOfVisitors();
        waterRide.printRideHistory();
    }

    public void partFourB() {
        System.out.println("=== Part 4B: Sorting Ride History ===");

        Ride ferrisWheel = new Ride("Sky Wheel", "Ferris Wheel", 12, null);

        // Add visitors in unsorted order
        Visitor v1 = new Visitor("Zack", 45, "zack@email.com", "V006", "Standard", false);
        Visitor v2 = new Visitor("Amy", 22, "amy@email.com", "V007", "Premium", true);
        Visitor v3 = new Visitor("Brian", 35, "brian@email.com", "V008", "Standard", false);

        ferrisWheel.addVisitorToHistory(v1);
        ferrisWheel.addVisitorToHistory(v2);
        ferrisWheel.addVisitorToHistory(v3);

        System.out.println("Before sorting:");
        ferrisWheel.printRideHistory();

        ferrisWheel.sortRideHistory();

        System.out.println("After sorting:");
        ferrisWheel.printRideHistory();
    }

    public void partFive() {
        System.out.println("=== Part 5: Running Ride Cycle ===");

        Employee operator = new Employee("Sarah", 26, "sarah@park.com", "EMP002", "Operator", 50000);
        Ride coaster = new Ride("Dragon Coaster", "Roller Coaster", 4, operator);

        // Add visitors to queue
        for (int i = 1; i <= 6; i++) {
            Visitor visitor = new Visitor("Visitor" + i, 20 + i, "visitor" + i + "@email.com",
                    "V10" + i, "Standard", false);
            coaster.addVisitorToQueue(visitor);
        }

        coaster.printQueue();
        coaster.runOneCycle();
        coaster.printQueue();
        coaster.printRideHistory();
    }

    public void partSix() {
        System.out.println("=== Part 6: Writing to File ===");

        Ride ride = new Ride("Haunted Mansion", "Dark Ride", 6, null);

        Visitor v1 = new Visitor("Daniel", 27, "daniel@email.com", "V011", "Standard", false);
        Visitor v2 = new Visitor("Emma", 24, "emma@email.com", "V012", "Premium", true);

        ride.addVisitorToHistory(v1);
        ride.addVisitorToHistory(v2);

        ride.exportRideHistory("ride_history.csv");
    }

    public void partSeven() {
        System.out.println("=== Part 7: Reading from File ===");

        Ride newRide = new Ride("New Attraction", "Family Ride", 10, null);
        newRide.importRideHistory("ride_history.csv");
        newRide.printRideHistory();
    }
}