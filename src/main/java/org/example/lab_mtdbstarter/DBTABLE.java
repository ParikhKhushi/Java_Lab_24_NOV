package org.example.lab_mtdbstarter;

public class DBTABLE {

    public static final String CREATE_COIN_TABLE =
            "CREATE TABLE IF NOT EXISTS " + DBConst.TABLE_COIN_TABLE + " ("
                    + DBConst.TABLE_COLUMN_ID + " INTEGER PRIMARY KEY AUTO_INCREMENT, "
                    + DBConst.TABLE_COLUMN_NAME + " VARCHAR(55) NOT NULL, "
                    + DBConst.TABLE_COLUMN_CONDITION + " VARCHAR(255) NOT NULL, "
                    + DBConst.TABLE_COLUMN_LOCATION + " VARCHAR(40) NOT NULL, "
                    + DBConst.TABLE_COLUMN_YEAR + " INT NOT NULL );";
}
