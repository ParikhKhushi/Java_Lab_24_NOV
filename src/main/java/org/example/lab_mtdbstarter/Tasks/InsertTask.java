package org.example.lab_mtdbstarter.Tasks;

import org.example.lab_mtdbstarter.DBConst;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class InsertTask implements Runnable{
    private String coinName;
    private String coinCondition;
    private String coinLocation;

    public InsertTask(int coinYear, String coinLocation, String coinCondition, String coinName) {
        this.coinYear = coinYear;
        this.coinLocation = coinLocation;
        this.coinCondition = coinCondition;
        this.coinName = coinName;
    }

    private int coinYear;
    @Override
    public void run() {
        String sql = "INSERT INTO " + DBConst.TABLE_COIN_TABLE + " (" +
                DBConst.TABLE_COLUMN_NAME + ", " +
                DBConst.TABLE_COLUMN_CONDITION + ", " +
                DBConst.TABLE_COLUMN_LOCATION + ", " +
                DBConst.TABLE_COLUMN_YEAR + ") VALUES (?,?,?,?)";

        try (
                Connection connection = DriverManager.getConnection(
                        "jdbc:mysql://localhost/" + DBConst.DB_NAME,
                        DBConst.DB_USER,
                        DBConst.DB_PASS);
                PreparedStatement statement = connection.prepareStatement(sql)
        ) {
            statement.setString(1, coinName);
            statement.setString(2, coinCondition);
            statement.setString(3, coinLocation);
            statement.setInt(4, coinYear);

            int rows = statement.executeUpdate();
            if (rows > 0) {
                System.out.println("Data added successfully");
            } else {
                System.out.println("Error, Please try again!");
            }
        } catch (SQLException ex) {
            System.out.println("SQL EXCEPTION: " + ex.getMessage());
        }
    }
}
