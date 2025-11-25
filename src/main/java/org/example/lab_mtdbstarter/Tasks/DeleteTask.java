package org.example.lab_mtdbstarter.Tasks;

import org.example.lab_mtdbstarter.DBConst;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DeleteTask implements Runnable{
    private int coinID;
    @Override
    public void run() {
        String sql = "DELETE FROM " + DBConst.TABLE_COIN_TABLE
                + " WHERE " + DBConst.TABLE_COLUMN_ID + " = ?";

        try
                (
                       Connection connection = DriverManager.getConnection(
                        "jdbc:mysql://localhost/" + DBConst.DB_NAME,
                        DBConst.DB_USER,
                        DBConst.DB_PASS);
                        )
        {
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setInt(1, coinID);
            int rows = statement.executeUpdate();
            if (rows > 0){
                System.out.println("Deleted successfully");
            }
            else {
                System.out.println("Error");
            }
        }
        catch (SQLException ex){
            System.out.println("SQL EXCEPTION: " + ex.getMessage());
        }

    }

    public DeleteTask(int coinID) {
        this.coinID = coinID;
    }

    public int getCoinID() {
        return coinID;
    }

    public void setCoinID(int coinID) {
        this.coinID = coinID;
    }
}
