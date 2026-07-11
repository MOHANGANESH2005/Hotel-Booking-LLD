public class User {

    private int userId;
    private String userName;
    private String password;
    private Role role;

    User(int userId, String userName, String password, Role role) {
        this.userId = userId;
        this.userName = userName;
        this.password = password;
        this.role = role;
    }

    int getUserId() {
        return userId;
    }

    String getUserName() {
        return userName;
    }

    String getPassword() {
        return password;
    }

    Role getRole() {
        return role;
    }

}
