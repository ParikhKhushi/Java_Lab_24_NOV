package org.example.lab_mtdbstarter.Tasks;

import com.mysql.jdbc.MySQLConnection;
import org.example.lab_mtdbstarter.DBConst;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectTask implements Runnable{
    private static Connection connection;
    @Override
    public void run() {
        try
        {
            connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost/" + DBConst.DB_NAME,
                    DBConst.DB_USER,
                    DBConst.DB_PASS);
            if (connection != null){
                System.out.println("Connected Successfully");
            }
            else {
                System.out.println("Error connecting db");
            }

        }
        catch (SQLException e){
            System.out.println("SQL EXCEPTION: " + e.getMessage());
        }
    }
}
