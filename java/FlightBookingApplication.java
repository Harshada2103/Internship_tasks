
import java.util.ArrayList;
import java.util.Scanner;

// Parent class
abstract class Passenger {
    String name;
    int age;

    Passenger(String name, int age) {
        this.name = name;
        this.age = age;
    }

    abstract double getDiscount();
    abstract String getType();
}

// Child class
class RegularPassenger extends Passenger {

    RegularPassenger(String name, int age) {
        super(name, age);
    }

    double getDiscount() {
        return 0;
    }

    String getType() {
        return "Regular";
    }
}

// Child class
class StudentPassenger extends Passenger {

    StudentPassenger(String name, int age) {
        super(name, age);
    }

    double getDiscount() {
        return 0.10;
    }

    String getType() {
        return "Student";
    }
}

// Flight class
class Flight {
    String code, airline, source, destination;
    int seats;
    double fare;

    Flight(String code, String airline, String source,
           String destination, int seats, double fare) {

        this.code = code;
        this.airline = airline;
        this.source = source;
        this.destination = destination;
        this.seats = seats;
        this.fare = fare;
    }

    void display() {
        System.out.println(code + " | " + airline + " | " +
                source + " to " + destination +
                " | Seats: " + seats +
                " | Base Fare: Rs." + fare);
    }
}

// Booking class
class Booking {
    String bookingId;
    Flight flight;
    Passenger passenger;
    int tickets;

    double subtotal, discount, total;

    Booking(String bookingId, Flight flight,
            Passenger passenger, int tickets) {

        this.bookingId = bookingId;
        this.flight = flight;
        this.passenger = passenger;
        this.tickets = tickets;

        subtotal = flight.fare * tickets;
        discount = subtotal * passenger.getDiscount();
        total = subtotal - discount;
    }

    void displaySummary() {
        System.out.println("\nBooking ID: " + bookingId);

        System.out.println("Flight: " + flight.code + " | " +
                flight.source + " to " + flight.destination);

        System.out.println("Passenger: " + passenger.name);
        System.out.println("Age: " + passenger.age);
        System.out.println("Passenger Type: " + passenger.getType());
        System.out.println("Tickets: " + tickets);

        System.out.println("Base Fare per Ticket: Rs." + flight.fare);
        System.out.println("Subtotal: Rs." + subtotal);

        System.out.println("Discount (" +
                (passenger.getDiscount() * 100) +
                "%): Rs." + discount);

        System.out.println("Final Amount: Rs." + total);
    }
}

// Main booking system
class FlightBookingSystem {

    Scanner sc = new Scanner(System.in);

    ArrayList<Flight> flights = new ArrayList<>();
    ArrayList<Booking> bookings = new ArrayList<>();

    int bookingCounter = 1001;

    FlightBookingSystem() {

        flights.add(new Flight(
                "PN101", "Air India", "Pune", "Delhi", 20, 4000));

        flights.add(new Flight(
                "MB102", "IndiGo", "Mumbai", "Bengaluru", 30, 5000));

        flights.add(new Flight(
                "PN103", "Akasa Air", "Pune", "Hyderabad", 25, 3500));
    }

    // Display flights
    void displayFlights() {
        System.out.println("\nAvailable Flights:");

        for (Flight f : flights) {
            f.display();
        }
    }

    // Find flight
    Flight findFlight(String code) {

        for (Flight f : flights) {
            if (f.code.equalsIgnoreCase(code)) {
                return f;
            }
        }

        return null;
    }

    // Read integer safely
    int readInt(String message) {
        System.out.print(message);

        try {
            return Integer.parseInt(sc.nextLine());
        } catch (Exception e) {
            return -1;
        }
    }

    // Book flight
    void bookFlight() {

        System.out.print("Enter flight code: ");
        String code = sc.nextLine().trim();

        Flight flight = findFlight(code);

        System.out.print("Enter passenger name: ");
        String name = sc.nextLine().trim();

        int age = readInt("Enter age: ");

        System.out.print("Passenger type (Regular/Student): ");
        String type = sc.nextLine().trim();

        int tickets = readInt("Enter number of tickets: ");

        // Validate flight
        if (flight == null) {
            System.out.println("Invalid flight code.");
            return;
        }

        // Validate name
        if (name.isEmpty()) {
            System.out.println("Passenger name cannot be blank.");
            return;
        }

        // Validate age
        if (age <= 0) {
            System.out.println("Age must be greater than zero.");
            return;
        }

        // Validate tickets
        if (tickets <= 0) {
            System.out.println("Ticket count must be greater than zero.");
            return;
        }

        // Validate passenger type
        Passenger passenger;

        if (type.equalsIgnoreCase("Regular")) {
            passenger = new RegularPassenger(name, age);
        } else if (type.equalsIgnoreCase("Student")) {
            passenger = new StudentPassenger(name, age);
        } else {
            System.out.println("Invalid passenger type.");
            return;
        }

        // Check available seats
        if (tickets > flight.seats) {
            System.out.println("Booking failed: Not enough seats available.");
            System.out.println("No booking was created. Available seats remain unchanged.");
            return;
        }

        // Create booking
        String id = "BK" + bookingCounter;

        Booking booking = new Booking(
                id, flight, passenger, tickets);

        // Update seats
        flight.seats = flight.seats - tickets;

        // Save booking
        bookings.add(booking);

        bookingCounter++;

        System.out.println("\nBooking confirmed!");

        booking.displaySummary();
    }

    // View latest booking
    void viewBooking() {

        if (bookings.size() == 0) {
            System.out.println("No booking found.");
        } else {
            Booking b = bookings.get(bookings.size() - 1);
            b.displaySummary();
        }
    }

    // Main menu
    void start() {

        System.out.println("Welcome to Kiran Air Booking");

        while (true) {

            System.out.println("\n1. View Flights");
            System.out.println("2. Book Flight");
            System.out.println("3. View Booking");
            System.out.println("4. Exit");

            int choice = readInt("Enter choice: ");

            if (choice == 1) {
                displayFlights();
            } else if (choice == 2) {
                bookFlight();
            } else if (choice == 3) {
                viewBooking();
            } else if (choice == 4) {
                System.out.println(
                        "Thank you for using Kiran Air Booking!");
                break;
            } else {
                System.out.println("Invalid choice. Please enter 1 to 4.");
            }
        }

        sc.close();
    }
}

// Main class
public class FlightBookingApplication {

    public static void main(String[] args) {

        FlightBookingSystem system = new FlightBookingSystem();

        system.start();
    }
}
