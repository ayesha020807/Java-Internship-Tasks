import java.io.*;
import java.util.*;

// ---------- Room ----------
class Room {
    int number;
    String type;
    double price;
    boolean booked;

    Room(int number, String type, double price) {
        this.number = number;
        this.type = type;
        this.price = price;
    }

    public String toString() {
        return "Room: " + number + " | Type: " + type + " | Price: Rs." + price
                + " | Status: " + (booked ? "Booked" : "Available");
    }
}

// ---------- Booking ----------
class Booking {
    int id;
    String guest;
    int roomNumber;
    String roomType;
    int nights;
    double total;
    String paymentMethod;
    String paymentStatus;

    Booking(int id, String guest, int roomNumber, String roomType, int nights,
            double total, String paymentMethod, String paymentStatus) {
        this.id = id;
        this.guest = guest;
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.nights = nights;
        this.total = total;
        this.paymentMethod = paymentMethod;
        this.paymentStatus = paymentStatus;
    }

    String toFileLine() {
        return id + "|" + guest + "|" + roomNumber + "|" + roomType + "|" + nights
                + "|" + total + "|" + paymentMethod + "|" + paymentStatus;
    }

    static Booking fromFileLine(String line) {
        String[] p = line.split("\\|");
        return new Booking(Integer.parseInt(p[0]), p[1], Integer.parseInt(p[2]), p[3],
                Integer.parseInt(p[4]), Double.parseDouble(p[5]), p[6], p[7]);
    }

    void display() {
        System.out.println("--------------------------------");
        System.out.println("Booking ID     : " + id);
        System.out.println("Guest Name     : " + guest);
        System.out.println("Room Number    : " + roomNumber);
        System.out.println("Room Type      : " + roomType);
        System.out.println("Nights         : " + nights);
        System.out.println("Total Amount   : Rs." + total);
        System.out.println("Payment Method : " + paymentMethod);
        System.out.println("Payment Status : " + paymentStatus);
        System.out.println("--------------------------------");
    }
}

// ---------- Payment (simulation) ----------
class Payment {
    static Booking process(Scanner sc, Booking b) {
        System.out.println("\n--- Payment ---");
        System.out.println("Amount to pay: Rs." + b.total);
        System.out.println("1. Credit/Debit Card");
        System.out.println("2. UPI");
        System.out.println("3. Cash");
        System.out.print("Choose payment method: ");
        String m = sc.nextLine().trim();
        switch (m) {
            case "1": b.paymentMethod = "Card"; break;
            case "2": b.paymentMethod = "UPI"; break;
            case "3": b.paymentMethod = "Cash"; break;
            default:
                System.out.println("Invalid method. Payment failed.");
                b.paymentStatus = "Failed";
                return b;
        }
        System.out.print("Confirm payment of Rs." + b.total + " (y/n): ");
        String confirm = sc.nextLine().trim();
        if (confirm.equalsIgnoreCase("y") || confirm.equalsIgnoreCase("yes")) {
            b.paymentStatus = "Paid";
            System.out.println("Payment successful!");
        } else {
            b.paymentStatus = "Failed";
            System.out.println("Payment cancelled.");
        }
        return b;
    }
}

// ---------- HotelManager ----------
class HotelManager {
    private static final String FILE = "bookings.txt";
    private List<Room> rooms = new ArrayList<>();
    private List<Booking> bookings = new ArrayList<>();
    private int nextId = 1;

    HotelManager() {
        rooms.add(new Room(101, "Single", 1000));
        rooms.add(new Room(102, "Single", 1000));
        rooms.add(new Room(201, "Double", 2000));
        rooms.add(new Room(202, "Double", 2000));
        rooms.add(new Room(301, "Deluxe", 3500));
        loadBookings();
    }

    private Room findRoom(int number) {
        for (Room r : rooms) if (r.number == number) return r;
        return null;
    }

    // ---- File I/O ----
    private void loadBookings() {
        File f = new File(FILE);
        if (!f.exists()) return;
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                Booking b = Booking.fromFileLine(line);
                bookings.add(b);
                Room r = findRoom(b.roomNumber);
                if (r != null) r.booked = true;
                if (b.id >= nextId) nextId = b.id + 1;
            }
        } catch (Exception e) {
            System.out.println("Could not load bookings: " + e.getMessage());
        }
    }

    private void saveBookings() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE))) {
            for (Booking b : bookings) pw.println(b.toFileLine());
        } catch (IOException e) {
            System.out.println("Could not save bookings: " + e.getMessage());
        }
    }

    // ---- Features ----
    void viewRooms() {
        System.out.println();
        for (Room r : rooms) System.out.println(r);
    }

    void searchRooms(Scanner sc) {
        System.out.println("\nSearch by: 1. Category  2. Max price  3. Available only");
        System.out.print("Choose: ");
        String c = sc.nextLine().trim();
        boolean found = false;
        System.out.println();
        switch (c) {
            case "1":
                System.out.print("Enter category (Single/Double/Deluxe): ");
                String type = sc.nextLine().trim();
                for (Room r : rooms)
                    if (r.type.equalsIgnoreCase(type)) { System.out.println(r); found = true; }
                break;
            case "2":
                System.out.print("Enter max price: ");
                try {
                    double max = Double.parseDouble(sc.nextLine().trim());
                    for (Room r : rooms)
                        if (r.price <= max) { System.out.println(r); found = true; }
                } catch (NumberFormatException e) {
                    System.out.println("Invalid price.");
                    return;
                }
                break;
            case "3":
                for (Room r : rooms)
                    if (!r.booked) { System.out.println(r); found = true; }
                break;
            default:
                System.out.println("Invalid option.");
                return;
        }
        if (!found) System.out.println("No rooms found.");
    }

    void bookRoom(Scanner sc) {
        try {
            System.out.print("Enter guest name: ");
            String name = sc.nextLine().trim();
            if (name.isEmpty()) { System.out.println("Name cannot be empty."); return; }
            System.out.print("Enter room number: ");
            int num = Integer.parseInt(sc.nextLine().trim());
            Room r = findRoom(num);
            if (r == null) { System.out.println("Room does not exist."); return; }
            if (r.booked) { System.out.println("Room is already booked."); return; }
            System.out.print("Enter number of nights: ");
            int nights = Integer.parseInt(sc.nextLine().trim());
            if (nights <= 0) { System.out.println("Nights must be at least 1."); return; }

            Booking b = new Booking(nextId, name, r.number, r.type, nights,
                    r.price * nights, "-", "Pending");
            Payment.process(sc, b);

            if (b.paymentStatus.equals("Paid")) {
                r.booked = true;
                bookings.add(b);
                nextId++;
                saveBookings();
                System.out.println("\nRoom booked successfully!");
                b.display();
            } else {
                System.out.println("Booking not completed because payment failed.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number.");
        }
    }

    void viewBookings() {
        if (bookings.isEmpty()) { System.out.println("\nNo bookings found."); return; }
        System.out.println();
        for (Booking b : bookings) b.display();
    }

    void cancelBooking(Scanner sc) {
        System.out.print("Enter booking ID to cancel: ");
        try {
            int id = Integer.parseInt(sc.nextLine().trim());
            Iterator<Booking> it = bookings.iterator();
            while (it.hasNext()) {
                Booking b = it.next();
                if (b.id == id) {
                    Room r = findRoom(b.roomNumber);
                    if (r != null) r.booked = false;
                    it.remove();
                    saveBookings();
                    System.out.println("Booking " + id + " cancelled. Refund of Rs."
                            + b.total + " initiated.");
                    return;
                }
            }
            System.out.println("Booking ID not found.");
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number.");
        }
    }
}

// ---------- Main ----------
public class HotelReservation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HotelManager hotel = new HotelManager();

        while (true) {
            System.out.println("\n===== HOTEL RESERVATION SYSTEM =====");
            System.out.println("1. View Rooms");
            System.out.println("2. Search Rooms");
            System.out.println("3. Book Room");
            System.out.println("4. View Bookings");
            System.out.println("5. Cancel Booking");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number between 1 and 6.");
                continue;
            }

            switch (choice) {
                case 1: hotel.viewRooms(); break;
                case 2: hotel.searchRooms(sc); break;
                case 3: hotel.bookRoom(sc); break;
                case 4: hotel.viewBookings(); break;
                case 5: hotel.cancelBooking(sc); break;
                case 6:
                    System.out.println("Thank you!");
                    sc.close();
                    return;
                default: System.out.println("Invalid choice.");
            }
        }
    }
}