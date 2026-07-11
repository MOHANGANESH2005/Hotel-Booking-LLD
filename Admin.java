public class Admin extends User{
    Admin(int userId,String userName,String password){
        super(userId, userName, password, Role.ADMIN);
    }
}
