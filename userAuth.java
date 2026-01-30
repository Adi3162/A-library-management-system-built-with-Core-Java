package project;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class userAuth extends database {

    Scanner sc = new Scanner(System.in);

  
    void userAuthMenu() throws SQLException, ClassNotFoundException {

        boolean run = true;

        while (run) {
            System.out.println("\n--- USER AUTH MENU ---");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Enter choice :- ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    register();
                    break;

                case 2:
                    sign();
                    break;

                case 3:
                    run = false;
                    System.out.println("Thank you");
                    break;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }

    // 🔹 USER REGISTER
    void register() throws SQLException {

        sc.nextLine(); 

        System.out.print("Enter name :- ");
        String name = sc.nextLine();

        int age;
        while (true) {
            System.out.print("Enter age :- ");
            age = sc.nextInt();
            if (age >= 5 && age <= 80) break;
            System.out.println("Invalid age ");
        }

        sc.nextLine();
        System.out.print("Enter gender (Male/Female/Other) :- ");
        String gender = sc.nextLine();

        System.out.print("Enter address :- ");
        String address = sc.nextLine();

        System.out.print("Create username :- ");
        String username = sc.next();

        System.out.print("Create password :- ");
        String password = sc.next();

        String insert =
                "insert into user(name,age,gender,address,username,password) " +
                "values(?,?,?,?,?,?)";

        PreparedStatement ps = cn.prepareStatement(insert);
        ps.setString(1, name);
        ps.setInt(2, age);
        ps.setString(3, gender);
        ps.setString(4, address);
        ps.setString(5, username);
        ps.setString(6, password);

        ps.executeUpdate();
        System.out.println("User registered successfully");
    }

    // 🔹 USER LOGIN
    void sign() throws SQLException, ClassNotFoundException {

        System.out.print("Enter username :- ");
        String username = sc.next();

        System.out.print("Enter password :- ");
        String password = sc.next();

        String check =
                "select * from user where username=? and password=?";

        PreparedStatement ps = cn.prepareStatement(check);
        ps.setString(1, username);
        ps.setString(2, password);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            System.out.println("Login successfull ");          
            user u = new user();
            u.cn = this.cn;   
            u.userMenu();

        } else {
            System.out.println("Invalid username or password ");
        }
    }

    
    public static void main(String[] args)
            throws SQLException, ClassNotFoundException {

        userAuth ua = new userAuth();
        ua.dbsetup();
        ua.userAuthMenu();
    }
}
