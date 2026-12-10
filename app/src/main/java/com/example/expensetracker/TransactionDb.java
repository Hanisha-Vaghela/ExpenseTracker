package com.example.expensetracker;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

public class TransactionDb {

    // Adds the "transactionname" column if it is missing. Old data is kept.
    public static void ensureNameColumn(SQLiteDatabase db) {
        boolean exists = false;
        Cursor cursor = db.rawQuery("PRAGMA table_info(transactiontable)", null);
        while (cursor.moveToNext()) {
            if (cursor.getString(1).equals("transactionname")) {
                exists = true;
            }
        }
        cursor.close();

        if (!exists) {
            db.execSQL("ALTER TABLE transactiontable ADD COLUMN transactionname VARCHAR(50)");
        }
    }
}
