import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        RoomStorage storager = new HotelRoomStorage();
        HotelUserStorage storageu = new HotelUserStorage();
        BookingStorage storageb = new HotelBookinStorage();

        LoginService loginService = new LoginService(storageu);
        AdminService servicea = new AdminService(storager);
        CustomerService servicec = new CustomerService(storager, storageb);

        while (true) {

            System.out.println("\n========== Hotel Booking System ==========");
            System.out.println("1. Admin Login");
            System.out.println("2. Customer Login");
            System.out.println("3. Exit");
            System.out.print("Enter Choice : ");

            int mainChoice = sc.nextInt();
            sc.nextLine();

            if (mainChoice == 3) {
                System.out.println("Thank you!");
                sc.close();
                return;
            }

            if (mainChoice != 1 && mainChoice != 2) {
                System.out.println("Invalid Choice.");
                continue;
            }

            System.out.print("Username : ");
            String username = sc.nextLine();

            System.out.print("Password : ");
            String password = sc.nextLine();

            User user = loginService.login(username, password);

            if (user == null) {
                System.out.println("Invalid Username or Password.");
                continue;
            }

            if (mainChoice == 1 && user.getRole() != Role.ADMIN) {
                System.out.println("Access denied. Admin only.");
                continue;
            }

            if (mainChoice == 2 && user.getRole() != Role.CUSTOMER) {
                System.out.println("Access denied. Customer only.");
                continue;
            }

            System.out.println("\nWelcome " + user.getUserName());

            if (mainChoice == 1) {

                while (true) {

                    System.out.println("\n===== Admin Menu =====");
                    System.out.println("1. Add Room");
                    System.out.println("2. View All rooms");
                    System.out.println("3. Search Room");
                    System.out.println("4. Delete Room");
                    System.out.println("5. Total Rooms");
                    System.out.println("6. Logout");

                    System.out.print("Enter Choice : ");
                    int choice = sc.nextInt();

                    if (choice == 6) {
                        System.out.println("Logged-out successfully!");
                        break;
                    }

                    switch (choice) {

                        case 1:
                            System.out.print("Room No : ");
                            int roomNo = sc.nextInt();
                            sc.nextLine();

                            Room room = storager.findRoomByRoomNo(roomNo);

                            if (room != null) {
                                System.out.println("Room already exists!");
                                break;
                            }

                            System.out.print("Room Type : ");
                            String roomType = sc.nextLine();

                            System.out.print("Price : ");
                            int price = sc.nextInt();

                            servicea.addRoom(roomNo, roomType, price);
                            break;

                        case 2:
                            servicea.viewAllRooms();
                            break;

                        case 3:
                            System.out.print("Room NO : ");
                            roomNo = sc.nextInt();

                            servicea.searchRoom(roomNo);
                            break;

                        case 4:
                            System.out.print("Room NO : ");
                            roomNo = sc.nextInt();

                            servicea.deleteRoom(roomNo);
                            break;

                        case 5:
                            servicea.totalRooms();
                            break;

                        default:
                            System.out.println("Invalid Choice.");
                    }
                }

            } else {

                while (true) {

                    System.out.println("\n===== User Menu =====");
                    System.out.println("1. View available Rooms");
                    System.out.println("2. Book room");
                    System.out.println("3. Checkout");
                    System.out.println("4. Search Room");
                    System.out.println("5. View my bookings");
                    System.out.println("6. Logout");

                    System.out.print("Enter Choice : ");
                    int choice = sc.nextInt();

                    if (choice == 6) {
                        System.out.println("Logged-out successfully!");
                        break;
                    }

                    switch (choice) {

                        case 1:
                            servicec.viewAvailableRooms();
                            break;

                        case 2:
                            System.out.print("Room NO : ");
                            int roomNo = sc.nextInt();
                            sc.nextLine();

                            System.out.print("User Name : ");
                            String userName = sc.nextLine();

                            servicec.bookRoomByRoomNo(userName, roomNo);
                            break;

                        case 3:
                            System.out.print("Room NO : ");
                            roomNo = sc.nextInt();

                            if (storager.findRoomByRoomNo(roomNo) == null) {
                                System.out.println("Room not found.");
                                break;
                            }

                            servicec.checkOut(roomNo);
                            break;

                        case 4:
                            System.out.print("Room NO : ");
                            roomNo = sc.nextInt();

                            servicec.searchRoom(roomNo);
                            break;

                        case 5:
                            sc.nextLine();

                            System.out.print("User Name : ");
                            userName = sc.nextLine();

                            servicec.viewMyBookings(userName);
                            break;

                        default:
                            System.out.println("Invalid Choice.");
                    }
                }
            }
        }
    }
}