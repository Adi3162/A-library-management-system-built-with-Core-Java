package project;

import java.sql.SQLException;
import java.util.Scanner;

public class login extends admin {

    void log() throws SQLException, ClassNotFoundException {
        int input;
        Scanner sc = new Scanner(System.in);

        boolean loki = true;
        while (loki) {
            System.out.println("===== Welcome to Library Management System =====");
            System.out.println("1. Admin");
            System.out.println("2. User");
            System.out.println("3. Exit");
            System.out.print("Enter the number :- ");

            input = sc.nextInt();

            switch (input) {

                case 1:
                    admin adminObj = new admin();
                    adminObj.dbsetup();
                    adminObj.sign();
                    break;

                case 2:
                    userAuth ua = new userAuth();
                    ua.dbsetup();
                    ua.userAuthMenu();
                    boolean authenticated = true; 
                    if (authenticated) {
                        user us = new user();
                        us.dbsetup();
                        us.userMenu();
                    }
                    break; 

                case 3:
                    System.out.println("Exiting application... Thank you!");
                    loki = false;
                    break;

                default:
                    System.out.println("Invalid input! Please enter 1, 2, or 3.");
            }
        }

        sc.close(); 
    }

    public static void main(String[] args) throws SQLException, ClassNotFoundException {
        login obj = new login();
        obj.dbsetup();
        obj.log();
    }
}

