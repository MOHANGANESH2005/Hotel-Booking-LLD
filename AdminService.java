import java.util.ArrayList;

public class AdminService {

    RoomStorage storage;
    
    AdminService(RoomStorage storage){
        this.storage = storage;
    }

    void addRoom(int roomNo,String roomType,int pricePerDay){
        Room room = new Room(roomNo, roomType, pricePerDay);
        storage.addRoom(room);
        System.out.println("Room added successfully!");
    }

    void viewAllRooms(){
        ArrayList<Room> rooms = storage.getAllRooms();
        if(rooms.isEmpty()){
            System.out.println("No rooms found!");
            return;
        }

        for(Room room : rooms){
            room.displayRoomDetails();
        }
    }


    void searchRoom(int roomNo){
        
        ArrayList<Room> rooms = storage.getAllRooms();
        for(Room room : rooms){
            if(room.getRoomNo() == roomNo){
                room.displayRoomDetails();
                return;
            }
        }

        System.out.println("Room not found!");

    }

    void deleteRoom(int roomNo){
        ArrayList<Room> rooms = storage.getAllRooms();
        Room room = storage.findRoomByRoomNo(roomNo);
        if (room == null) {
            System.out.println("Room not found!");
        }
        rooms.remove(room);
        System.out.println("Room deleted successfully!");
    }

    void totalRooms(){
        
        ArrayList<Room> rooms = storage.getAllRooms();
        System.out.println("Total rooms : "+rooms.size());
    }
}
