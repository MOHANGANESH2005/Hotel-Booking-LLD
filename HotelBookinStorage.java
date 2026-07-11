import java.util.ArrayList;

public class HotelBookinStorage implements BookingStorage {
    private ArrayList<Bookings> bookings = new ArrayList<>();

    public void addBooking(Bookings booking){
        bookings.add(booking);
    }

    public ArrayList<Bookings> getAllBookings(){
        return bookings;
 
    }

    public Bookings findBookingByNo(int roomNo){
        for(Bookings booking : bookings){
            if(booking.getRoomNo() == roomNo){
                return booking;
            }
        }
        return null;
    }
}
