package com.nct.quanlynuochoa.sqlite;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DBHelper extends SQLiteOpenHelper {
    private static final String DB_NAME = "QuanLyNuocHoa.db";
    private static final int DB_VERSION = 1;

    public static final String TABLE_USER = "users";
    public static final String COL_USER_ID = "id";
    public static final String COL_USER_NAME = "username";
    public static final String COL_USER_PASS = "password";

    public static final String TABLE_NUOC_HOA = "nuoc_hoa";
    public static final String COL_NH_ID = "id";
    public static final String COL_NH_MA = "ma";
    public static final String COL_NH_TEN = "ten";
    public static final String COL_NH_THUONG_HIEU = "thuong_hieu";
    public static final String COL_NH_GIA = "gia";
    public static final String COL_NH_DUNG_TICH = "dung_tich";
    public static final String COL_NH_GIOI_TINH = "gioi_tinh";
    public static final String COL_NH_MO_TA = "mo_ta";

    public DBHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createUserTable = "CREATE TABLE " + TABLE_USER + " (" +
                COL_USER_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_USER_NAME + " TEXT UNIQUE NOT NULL, " +
                COL_USER_PASS + " TEXT NOT NULL)";
        db.execSQL(createUserTable);

        String createNuocHoaTable = "CREATE TABLE " + TABLE_NUOC_HOA + " (" +
                COL_NH_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_NH_MA + " TEXT UNIQUE NOT NULL, " +
                COL_NH_TEN + " TEXT NOT NULL, " +
                COL_NH_THUONG_HIEU + " TEXT NOT NULL, " +
                COL_NH_GIA + " REAL NOT NULL, " +
                COL_NH_DUNG_TICH + " INTEGER NOT NULL, " +
                COL_NH_GIOI_TINH + " TEXT NOT NULL, " +
                COL_NH_MO_TA + " TEXT)";
        db.execSQL(createNuocHoaTable);

        // Insert mặc định user
        db.execSQL("INSERT INTO " + TABLE_USER + " (" + COL_USER_NAME + ", " + COL_USER_PASS + ") VALUES ('admin', 'admin')");

        // Seed dữ liệu nước hoa mẫu
        db.execSQL("INSERT INTO " + TABLE_NUOC_HOA + " (" +
                COL_NH_MA + ", " + COL_NH_TEN + ", " + COL_NH_THUONG_HIEU + ", " + COL_NH_GIA + ", " +
                COL_NH_DUNG_TICH + ", " + COL_NH_GIOI_TINH + ", " + COL_NH_MO_TA + ") VALUES " +
                "('NH001', 'Chanel No.5', 'Chanel', 2950000, 100, 'Nữ', 'Hương hoa cổ điển, sang trọng.')," +
                "('NH002', 'Dior Sauvage', 'Dior', 2650000, 100, 'Nam', 'Mùi gỗ cay tươi mát.')," +
                "('NH003', 'Bright Crystal', 'Versace', 2150000, 90, 'Nữ', 'Ngọt dịu, trẻ trung và quyến rũ.')");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NUOC_HOA);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USER);
        onCreate(db);
    }
}
