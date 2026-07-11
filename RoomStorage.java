import java.util.ArrayList;

public interface RoomStorage {
    void addRoom(Room room);

    Room findRoomByRoomNo(int roomNo);

    void deleteRoom(int roomNo);

    ArrayList<Room> getAllRooms();
}
