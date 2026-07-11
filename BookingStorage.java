import java.util.ArrayList;

interface BookingStorage {
    void addBooking(Bookings booking);
    Bookings findBookingByNo(int roomNo);
    ArrayList<Bookings> getAllBookings();
}
