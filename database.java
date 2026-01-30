package project;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class database {

    Connection cn;
    PreparedStatement ps;

    void dbsetup() throws ClassNotFoundException, SQLException {

        Class.forName("com.mysql.cj.jdbc.Driver");

        String url = "jdbc:mysql://localhost:3306/admin";
        String username = "root";
        String password = "";

        cn = DriverManager.getConnection(url, username, password);

        
        String create = "create table data (Id int primary key, username varchar(100), password varchar(100))";
        ps = cn.prepareStatement(create);
//      ps.execute();

        
        String create1 = "create table book (Book_id int primary key, Book_name varchar(100), Book_author varchar(100), status varchar(20))";
        ps = cn.prepareStatement(create1);
//        ps.execute();
        String create2 =  "create table user (user_id int primary key auto_increment, name varchar(100), age int, gender varchar(10), address varchar(200), username varchar(100), password varchar(100))";
        ps = cn.prepareStatement(create2);
//        ps.execute();
        
        
        
    }

    public static void main(String[] args)
            throws ClassNotFoundException, SQLException {

        database db = new database();
        db.dbsetup();
    }
}

