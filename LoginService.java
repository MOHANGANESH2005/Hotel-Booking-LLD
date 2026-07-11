public class LoginService {

    UserStorage storage;

    LoginService(UserStorage storage) {
        this.storage = storage;
    }

    public User login(String userName, String password) {
        User user = storage.login(userName, password);
        return user;
    }
}
