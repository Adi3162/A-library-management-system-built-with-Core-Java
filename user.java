package project;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class user extends database {

    void userMenu() throws SQLException {

        Scanner sc = new Scanner(System.in);
        boolean userMenu = true;

        while (userMenu) {
            System.out.println("\n----- USER MENU -----");
            System.out.println("1. View Books");
            System.out.println("2. Search Book");
            System.out.println("3. Borrow Book");
            System.out.println("4. Return Book");
            System.out.println("5. Logout");
            System.out.print("Enter choice :- ");

            int choice1 = sc.nextInt();

            switch (choice1) {

               // View Book
                case 1: {
                    String view = "select * from book";
                    PreparedStatement ps1 = cn.prepareStatement(view);
                    ResultSet rs1 = ps1.executeQuery();

                    System.out.println("\nID  Name  Author  Status");
                    while (rs1.next()) {
                        System.out.println(rs1.getInt("Book_id") + "  " +rs1.getString("Book_name") + "  " +rs1.getString("Book_author") + "  " +rs1.getString("status"));
                    }
                    break;
                }

                //  Search Book
                case 2: {
                    System.out.print("Enter book name :- ");
                    sc.nextLine(); 
                    String name = sc.nextLine();

                    String search = "select * from book where Book_name=?";
                    PreparedStatement ps2 = cn.prepareStatement(search);
                    ps2.setString(1, name);

                    ResultSet rs2 = ps2.executeQuery();
                    if (rs2.next()) {
                        System.out.println("Book found ");
                        System.out.println(rs2.getInt("Book_id") + "  " +rs2.getString("Book_name") + "  " +rs2.getString("Book_author") + "  " +rs2.getString("status"));
                    } 
                    else {
                        System.out.println("Book not found ");
                    }
                    break;
                }

                // 🔹 Borrow Book
                case 3: {
                    System.out.print("Enter book id to borrow :- ");
                    int take = sc.nextInt();

                    String borrow ="update book set status='Issued' " + "where Book_id=? and status='Available'";
                    PreparedStatement ps3 = cn.prepareStatement(borrow);
                    ps3.setInt(1, take);

                    if (ps3.executeUpdate() > 0) 
                    {
                        System.out.println("Book borrowed successfully");
                    } 
                    else {
                        System.out.println("Book already issued or invalid ID ");
                    }
                    break;
                }

                // 🔹 Return Book
                case 4: {
                    System.out.print("Enter book id to return :- ");
                    int rid = sc.nextInt();

                    String ret =
                            "update book set status='Available' " +
                            "where Book_id=? and status='Issued'";

                    PreparedStatement ps4 = cn.prepareStatement(ret);
                    ps4.setInt(1, rid);

                    if (ps4.executeUpdate() > 0) {
                        System.out.println("Book returned successfully");
                    } else {
                        System.out.println("Invalid return attempt");
                    }
                    break;
                }

                // 🔹 Logout
                case 5:
                    userMenu = false;
                    System.out.println("User logged out");
                    break;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }

    // 🔹 Main Method
    public static void main(String[] args)
            throws ClassNotFoundException, SQLException {

        user us = new user();
        us.dbsetup();
        us.userMenu();
    }
}
