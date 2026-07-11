import java.util.ArrayList;

public class HotelUserStorage implements UserStorage {
    private ArrayList<User> users = new ArrayList<>();

    HotelUserStorage(){
        users.add(new Admin(1, "Admin", "admin123"));
        users.add(new Customer(100, "Bharath", "bharath123"));
        users.add(new Customer(101, "Mohan Ganesh", "mohanganesh123"));
    }

    public void addUser(User user){
        users.add(user);
    }

    public ArrayList<User> getAllUsers(){
        return users;
    }

    public User findUserById(int userId){
        for(User user : users){
            if(user.getUserId() == userId && user.getRole() == Role.CUSTOMER){
                return user;
            }
        }
        return null;
    }

    public User login(String username , String password){
        for(User user : users){
            if(user.getUserName().equals(username) && user.getPassword().equals(password)){
                return user;
            }
        }
        return null;
    }
}
