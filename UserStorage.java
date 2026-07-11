import java.util.ArrayList;

interface UserStorage {

    void addUser(User user);

    User findUserById(int userId);

    ArrayList<User> getAllUsers();

    User login(String userName, String password);
}