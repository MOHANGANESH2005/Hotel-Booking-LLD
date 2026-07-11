public class Customer extends User{
    boolean isLoggedIn;
    Customer(int userId,String userName,String password){
        super(userId,userName,password,Role.CUSTOMER);
        this.isLoggedIn = true;
    }


}
