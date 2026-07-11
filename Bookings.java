public class Bookings {
    Room room;
    User user;
    private String userName;
    private int roomNo;

    Bookings(String userName,int roomNo){
        this.userName = userName;
        this.roomNo = roomNo;
    }

    String getUserName(){
        return userName;
    }

    int getRoomNo(){
        return roomNo;
    }

    void displayBookings(){
        System.out.println("=========BOOKINGS============");
        System.out.println("User Name : "+userName);
        System.out.println("Room No : "+roomNo);
        System.out.println("=============================");
    }
}
