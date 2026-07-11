import java.util.ArrayList;

public class HotelRoomStorage implements RoomStorage {
    private ArrayList<Room> rooms = new ArrayList<>();

    HotelRoomStorage(){
        rooms.add(new Room(101, "Single", 120));
        rooms.add(new Room(102, "Double", 240));
    }

    public void addRoom(Room room) {
        rooms.add(room);
    }

    public Room findRoomByRoomNo(int roomNo) {
        for (Room room : rooms) {
            if (room.getRoomNo() == roomNo) {
                return room;
            }
        }
        return null;
    }

    public void deleteRoom(int roomNo) {
        Room room = findRoomByRoomNo(roomNo);
        if (room == null) {
            System.out.println("Room not found!");
        }

        rooms.remove(room);
    }

    public ArrayList<Room> getAllRooms() {
        return rooms;
    }
}
