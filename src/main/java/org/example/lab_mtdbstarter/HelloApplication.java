package org.example.lab_mtdbstarter;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;

import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import org.example.lab_mtdbstarter.Tasks.DeleteTask;
import org.example.lab_mtdbstarter.Tasks.InsertTask;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        TextField deleteTF = new TextField();
        VBox container = new VBox(10);
        HBox deleteBox = new HBox(10);
        GridPane pane = new GridPane(5, 10);
        TextField coinNameTF = new TextField();
        TextField coinConditionTF = new TextField();
        TextField coinLocationTF = new TextField();
        TextField coinYearTF = new TextField();
        Button addDataBTN = new Button("Add to DB");

        pane.add(new Label("Coin Name: "), 0, 0);
        pane.add(coinNameTF, 1, 0);
        pane.add(new Label("Coin Condition: "), 0, 1);
        pane.add(coinConditionTF, 1, 1);
        pane.add(new Label("Coin Location: "), 0, 2);
        pane.add(coinLocationTF, 1, 2);
        pane.add(new Label("Coin Year: "), 0, 3);
        pane.add(coinYearTF, 1, 3);
        pane.add(addDataBTN,0,4);





        addDataBTN.setOnAction(e -> {
            try {
                int yearIntVal = Integer.parseInt(coinYearTF.getText().trim());

                Thread insertThread = new Thread(new InsertTask(yearIntVal, coinLocationTF.getText().trim(), coinConditionTF.getText().trim(), coinNameTF.getText().trim()));
                insertThread.start();
            } catch (Exception ex) {
                System.out.println("Exception: " + ex.getMessage());
            }
            coinNameTF.clear();
            coinLocationTF.clear();
            coinConditionTF.clear();
            coinYearTF.clear();
        });
        Button deleteBTN = getButton(deleteTF);

        deleteBox.getChildren().addAll(deleteTF, deleteBTN);

        container.getChildren().addAll(pane, deleteBox);

        Scene scene = new Scene(container);
        stage.setScene(scene);
        stage.show();

        try
                (
                        Connection connection = DriverManager.getConnection(
                                "jdbc:mysql://localhost/" + DBConst.DB_NAME,
                                DBConst.DB_USER,
                                DBConst.DB_PASS);
                        )
        {
            PreparedStatement statement = connection.prepareStatement(DBTABLE.CREATE_COIN_TABLE);
            statement.execute();

        }
        catch (SQLException ex){
            System.out.printf("Unwanted ex: " + ex.getLocalizedMessage());
        }
    }

    private static Button getButton(TextField deleteTF) {
        Button deleteBTN = new Button("DELETE");

        deleteBTN.setOnAction(e -> {
            String strVal = deleteTF.getText();
            if (strVal != null && !strVal.trim().isEmpty()) {
                try {
                    int intVal = Integer.parseInt(strVal.trim());
                    Thread deleteThread = new Thread(new DeleteTask(intVal));
                    deleteThread.start();
                } catch (NumberFormatException ex) {
                    System.out.println("Please enter a valid number");
                }
            } else {
                System.out.println("Please enter an ID to delete");
            }
            deleteTF.clear();
        });
        return deleteBTN;
    }
}
