package project;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class admin extends database {

    void sign() throws SQLException, ClassNotFoundException {

        Scanner sc = new Scanner(System.in);
        boolean input = true;

        while (input) {
            System.out.println("\nWelcome to Admin page");
            System.out.println("1. Login");
            System.out.println("2. Exit");
            System.out.print("Enter the number :- ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("Login option selected");

                    System.out.print("Enter the username :- ");
                    String admin_user = sc.next();

                    System.out.print("Enter the password :- ");
                    String admin_pass = sc.next();

                    String check = "select * from data where username=? and password=?";
                    PreparedStatement ps = cn.prepareStatement(check);
                    ps.setString(1, admin_user);
                    ps.setString(2, admin_pass);

                    ResultSet rs = ps.executeQuery();

                    if (rs.next()) {
                        System.out.println("Login successful");

                        book bok = new book();
                        bok.dbsetup();

                        boolean adminMainMenu = true;

                        while (adminMainMenu) {
                            System.out.println("\n--- Admin Options ---");
                            System.out.println("1. Create User");
                            System.out.println("2. Make changes in Book");
                            System.out.println("3. Logout");
                            System.out.print("Enter your choice :- ");

                            int adminChoice = sc.nextInt();

                            switch (adminChoice) {

                                case 1:
                                    System.out.println("Create User selected");
                                    userAuth ua = new userAuth();
                                    ua.dbsetup();
                                    ua.register();
                                    break;

                                case 2:
                                    boolean bookMenu = true;
                                    while (bookMenu) {
                                        System.out.println("\n--- Book Menu ---");
                                        System.out.println("1. Add Book");
                                        System.out.println("2. Update Book");
                                        System.out.println("3. Delete Book");
                                        System.out.println("4. View Book Database");
                                        System.out.println("5. Back");
                                        System.out.print("Enter your choice :- ");

                                        int bookChoice = sc.nextInt();

                                        switch (bookChoice) {
                                            case 1:
                                                bok.addBook();
                                                break;

                                            case 2:
                                                bok.updateBook();  
                                                break;

                                            case 3:
                                                bok.deleteBook();  
                                                break;

                                            case 4:
                                                bok.viewBooks();   
                                                break;

                                            case 5:
                                                bookMenu = false;
                                                break;

                                            default:
                                                System.out.println("Invalid choice!");
                                        }
                                    }
                                    break;

                                case 3:
                                    System.out.println("Logging out...");
                                    adminMainMenu = false;
                                    break;

                                default:
                                    System.out.println("Invalid choice!");
                            }
                        }

                    } else {
                        System.out.println("Invalid username or password");
                    }
                    break;

                case 2:
                    System.out.println("Exiting... Thank you!");
                    input = false;
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    public static void main(String[] args) throws SQLException, ClassNotFoundException {
        admin ad = new admin();
        ad.dbsetup();
        ad.sign();
    }
}

