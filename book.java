package project;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class book extends database {

    Scanner sc = new Scanner(System.in);

    // ================== Add Book ==================
    void addBook() throws SQLException, ClassNotFoundException {


        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Book Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Book Author: ");
        String author = sc.nextLine();

        String status = "Available";

        String insert = "insert into book values(?, ?, ?, ?)";
        ps = cn.prepareStatement(insert);
        ps.setInt(1, id);
        ps.setString(2, name);
        ps.setString(3, author);
        ps.setString(4, status);

        ps.executeUpdate();
        System.out.println("Book added successfully!");
    }

   

    // ================== Update Book ==================
    void updateBook() throws SQLException, ClassNotFoundException {


        System.out.print("Enter Book ID to Update: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter New Book Name: ");
        String name = sc.nextLine();

        System.out.print("Enter New Author Name: ");
        String author = sc.nextLine();

        String update = "update book set Book_name=?, Book_author=? where Book_id=?";
        ps = cn.prepareStatement(update);
        ps.setString(1, name);
        ps.setString(2, author);
        ps.setInt(3, id);

        int check = ps.executeUpdate();
        if (check > 0) {
            System.out.println("Book updated successfully!");
        } else {
            System.out.println("Book ID not found.");
        }
    }

    // ================== Delete Book ==================
    void deleteBook() throws SQLException, ClassNotFoundException {


        System.out.print("Enter Book ID to Delete: ");
        int id = sc.nextInt();

        String delete = "delete from book where Book_id=?";
        ps = cn.prepareStatement(delete);
        ps.setInt(1, id);

        int check1 = ps.executeUpdate();
        if (check1  > 0) {
            System.out.println("Book deleted successfully!");
        } else {
            System.out.println("Book ID not found.");
        }
    }
   
    // ================== View Books ==================
    void viewBooks() throws SQLException, ClassNotFoundException {


        String view = "select * from book";
        ps = cn.prepareStatement(view);
        ResultSet rs = ps.executeQuery();

        System.out.println("\n ID | Name | Author | Status");
        System.out.println("------------------------------------------");

        while (rs.next()) {
            System.out.println(rs.getInt("Book_id") + " | " +rs.getString("Book_name") + " | " +rs.getString("Book_author") + " | " +rs.getString("status"));
        }
    }
    
    // ================== Issue Book ==================
    void issueBook() throws SQLException, ClassNotFoundException {


        System.out.print("Enter Book ID to Issue: ");
        int id = sc.nextInt();

        String issue = "update book set status='Issued' where Book_id=? and status='Available'";
        ps = cn.prepareStatement(issue);
        ps.setInt(1, id);

        int check2 = ps.executeUpdate();
        if (check2 > 0) {
            System.out.println("Book issued successfully!");
        } else {
            System.out.println("Book not available or ID incorrect.");
        }
    }

    // ================== Return Book ==================
    void returnBook() throws SQLException, ClassNotFoundException {


        System.out.print("Enter Book ID to Return: ");
        int id = sc.nextInt();

        String return_book = "update book set status='Available' where Book_id=?";
        ps = cn.prepareStatement(return_book);
        ps.setInt(1, id);

        ps.executeUpdate();
        System.out.println("Book returned successfully!");
    }

    // ================== MAIN MENU ==================
    public static void main(String[] args) throws SQLException, ClassNotFoundException {
        book b = new book();
        b.dbsetup();   
        b.addBook();
        b.updateBook();
        b.deleteBook();
        b.issueBook();
        b.returnBook();
    }

    


}
