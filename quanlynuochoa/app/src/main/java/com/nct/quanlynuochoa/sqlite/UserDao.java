package com.nct.quanlynuochoa.sqlite;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

public class UserDao {
    private DBHelper dbHelper;

    public UserDao(Context context) {
        dbHelper = new DBHelper(context);
    }

    public boolean checkLogin(String username, String password) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        String query = "SELECT * FROM " + DBHelper.TABLE_USER +
                " WHERE " + DBHelper.COL_USER_NAME + "=? AND " + DBHelper.COL_USER_PASS + "=?";
        Cursor cursor = db.rawQuery(query, new String[]{username, password});
        boolean exists = cursor.getCount() > 0;
        cursor.close();
        db.close();
        return exists;
    }

    public boolean registerUser(String username, String password) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        try {
            db.execSQL("INSERT INTO " + DBHelper.TABLE_USER + " (" +
                    DBHelper.COL_USER_NAME + ", " + DBHelper.COL_USER_PASS + ") VALUES (?, ?)",
                    new Object[]{username, password});
            return true;
        } catch (Exception e) {
            return false;
        } finally {
            db.close();
        }
    }
}

