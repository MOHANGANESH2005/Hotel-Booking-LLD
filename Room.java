public class Room {
    private int roomNo;
    private String roomType;
    private int pricePerDay;
    private boolean available;

    Room(int roomNo, String roomType, int pricePerDay) {
        this.roomNo = roomNo;
        this.roomType = roomType;
        this.pricePerDay = pricePerDay;
        this.available = true;
    }

    int getRoomNo() {
        return roomNo;
    }

    String getRoomType() {
        return roomType;
    }

    int getPricePerDay() {
        return pricePerDay;
    }

    boolean getAvailable() {
        return available;
    }

    void setAvailable(boolean available) {
        this.available = available;
    }

    void displayRoomDetails() {
        System.out.println("=========================");
        System.out.println("Room No: " + roomNo);
        System.out.println("Room Type: " + roomType);
        System.out.println("Price (per day): " + pricePerDay);
        System.out.println("Status: " + available);
        System.out.println("===========================");

    }

}
