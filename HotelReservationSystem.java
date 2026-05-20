
import java.io.*;
import java.util.*;

class Room {

    int roomNumber;
    String category;
    double price;
    boolean isBooked;

    Room(int roomNumber, String category, double price) {
        this.roomNumber = roomNumber;
        this.category = category;
        this.price = price;
        this.isBooked = false;
    }
}

class Booking {

    String customerName;
    int roomNumber;
    String category;
    double amount;

    Booking(String customerName, int roomNumber, String category, double amount) {
        this.customerName = customerName;
        this.roomNumber = roomNumber;
        this.category = category;
        this.amount = amount;
    }
}

public class HotelReservationSystem {

    static ArrayList<Room> rooms = new ArrayList<>();
    static ArrayList<Booking> bookings = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        rooms.add(new Room(101, "Standard", 2000));
        rooms.add(new Room(102, "Deluxe", 3500));
        rooms.add(new Room(103, "Suite", 5000));

        int choice;

        do {
            System.out.println("\n===== HOTEL RESERVATION SYSTEM =====");
            System.out.println("1. View Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Booking");
            System.out.println("4. View Bookings");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    viewRooms();
                    break;

                case 2:
                    bookRoom();
                    break;

                case 3:
                    cancelBooking();
                    break;

                case 4:
                    viewBookings();
                    break;

                case 5:
                    saveBookings();
                    System.out.println("Thank You");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while (choice != 5);
    }

    static void viewRooms() {

        System.out.println("\nAvailable Rooms:");

        for (Room r : rooms) {

            if (!r.isBooked) {

                System.out.println(
                        "Room No: " + r.roomNumber
                        + " | Category: " + r.category
                        + " | Price: " + r.price
                );
            }
        }
    }

    static void bookRoom() {

        viewRooms();

        System.out.print("\nEnter Room Number: ");
        int roomNo = sc.nextInt();
        sc.nextLine();

        for (Room r : rooms) {

            if (r.roomNumber == roomNo && !r.isBooked) {

                System.out.print("Enter Customer Name: ");
                String name = sc.nextLine();

                System.out.println("Payment of Rs." + r.price + " Successful");

                r.isBooked = true;

                bookings.add(
                        new Booking(name, r.roomNumber, r.category, r.price)
                );

                System.out.println("Room Booked Successfully");

                return;
            }
        }

        System.out.println("Room Not Available");
    }

    static void cancelBooking() {

        System.out.print("Enter Room Number to Cancel: ");
        int roomNo = sc.nextInt();

        Iterator<Booking> iterator = bookings.iterator();

        while (iterator.hasNext()) {

            Booking b = iterator.next();

            if (b.roomNumber == roomNo) {

                iterator.remove();

                for (Room r : rooms) {

                    if (r.roomNumber == roomNo) {
                        r.isBooked = false;
                    }
                }

                System.out.println("Booking Cancelled");
                return;
            }
        }

        System.out.println("Booking Not Found");
    }

    static void viewBookings() {

        System.out.println("\nBooking Details:");

        for (Booking b : bookings) {

            System.out.println(
                    "Customer: " + b.customerName
                    + " | Room No: " + b.roomNumber
                    + " | Category: " + b.category
                    + " | Amount: " + b.amount
            );
        }
    }

    static void saveBookings() {

        try {

            FileWriter fw = new FileWriter("bookings.txt");

            for (Booking b : bookings) {

                fw.write(
                        b.customerName + " "
                        + b.roomNumber + " "
                        + b.category + " "
                        + b.amount + "\n"
                );
            }

            fw.close();

        } catch (Exception e) {

            System.out.println("File Error");
        }
    }
}
