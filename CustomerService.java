import java.util.ArrayList;

public class CustomerService {

    User user;
    BookingStorage storage3;
    RoomStorage storage;

    CustomerService(RoomStorage storage, BookingStorage storage3) {
        this.storage = storage;
        this.storage3 = storage3;
    }

    void viewAvailableRooms() {

        ArrayList<Room> rooms = storage.getAllRooms();

        if (rooms.isEmpty()) {
            System.out.println("No rooms available!");
            return;
        }

        boolean found = false;

        for (Room room : rooms) {
            if (room.getAvailable()) {
                room.displayRoomDetails();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No available rooms!");
        } else {
            System.out.println("Available rooms fetched successfully!");
        }
    }

    void bookRoomByRoomNo(String userName, int roomNo) {
        Room room = storage.findRoomByRoomNo(roomNo);
        if (room == null) {
            System.out.println("Room not found!");
            return;
        }

        if (room.getAvailable() == false) {
            System.out.println("Room is not available!");
            return;
        }

        room.setAvailable(false);
        Bookings booking = new Bookings(userName, roomNo);
        storage3.addBooking(booking);

        System.out.println("Room booked successfully!");
    }

    void checkOut(int roomNo) {
        Room room = storage.findRoomByRoomNo(roomNo);
        if (room == null) {
            System.out.println("Room not found!");
            return;
        }

        if (room.getAvailable() == true) {
            System.out.println("Room is already available!");
            return;
        }

        room.setAvailable(true);
        ArrayList<Bookings> bookings = storage3.getAllBookings();

        Bookings booking = storage3.findBookingByNo(roomNo);

        bookings.remove(booking);

        System.out.println("Room checked out successfully!");
    }

    void searchRoom(int roomNo) {
        Room room = storage.findRoomByRoomNo(roomNo);
        if (room == null) {
            System.out.println("Room not found");
        } else {
            room.displayRoomDetails();
        }
    }

    void viewMyBookings(String userName) {
        ArrayList<Bookings> bookings = storage3.getAllBookings();

        if (bookings.isEmpty()) {
            System.out.println("No bookings found!");
            return;
        }

        for (Bookings booking : bookings) {
            if (booking.getUserName().equals(userName)) {
                booking.displayBookings();
            } else {
                System.out.println("Booking not found!");
            }
        }
    }
}
