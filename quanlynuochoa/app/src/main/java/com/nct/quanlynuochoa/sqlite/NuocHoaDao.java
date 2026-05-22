package com.nct.quanlynuochoa.sqlite;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.nct.quanlynuochoa.model.NuocHoa;

import java.util.ArrayList;
import java.util.List;

public class NuocHoaDao {
    private final DBHelper dbHelper;

    public NuocHoaDao(Context context) {
        dbHelper = new DBHelper(context);
    }

    public List<NuocHoa> getAll() {
        List<NuocHoa> list = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.query(DBHelper.TABLE_NUOC_HOA, null, null, null, null, null, null);

        while (cursor.moveToNext()) {
            list.add(cursorToNuocHoa(cursor));
        }
        cursor.close();
        db.close();
        return list;
    }

    public boolean insert(NuocHoa nh) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        long result = db.insert(DBHelper.TABLE_NUOC_HOA, null, createContentValues(nh));
        db.close();
        return result != -1;
    }

    public boolean update(NuocHoa nh) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        int result = db.update(DBHelper.TABLE_NUOC_HOA, createContentValues(nh),
                DBHelper.COL_NH_ID + "=?", new String[]{String.valueOf(nh.getId())});
        db.close();
        return result > 0;
    }

    public boolean delete(int id) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        int result = db.delete(DBHelper.TABLE_NUOC_HOA,
                DBHelper.COL_NH_ID + "=?", new String[]{String.valueOf(id)});
        db.close();
        return result > 0;
    }

    public NuocHoa getById(int id) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.query(DBHelper.TABLE_NUOC_HOA, null,
                DBHelper.COL_NH_ID + "=?", new String[]{String.valueOf(id)}, null, null, null);

        NuocHoa nh = null;
        if (cursor.moveToFirst()) {
            nh = cursorToNuocHoa(cursor);
        }
        cursor.close();
        db.close();
        return nh;
    }

    private NuocHoa cursorToNuocHoa(Cursor cursor) {
        NuocHoa nh = new NuocHoa();
        nh.setId(cursor.getInt(cursor.getColumnIndexOrThrow(DBHelper.COL_NH_ID)));
        nh.setMa(cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.COL_NH_MA)));
        nh.setTen(cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.COL_NH_TEN)));
        nh.setThuongHieu(cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.COL_NH_THUONG_HIEU)));
        nh.setGia(cursor.getDouble(cursor.getColumnIndexOrThrow(DBHelper.COL_NH_GIA)));
        nh.setDungTich(cursor.getInt(cursor.getColumnIndexOrThrow(DBHelper.COL_NH_DUNG_TICH)));
        nh.setGioiTinh(cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.COL_NH_GIOI_TINH)));
        nh.setMoTa(cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.COL_NH_MO_TA)));
        return nh;
    }

    private ContentValues createContentValues(NuocHoa nh) {
        ContentValues values = new ContentValues();
        values.put(DBHelper.COL_NH_MA, nh.getMa());
        values.put(DBHelper.COL_NH_TEN, nh.getTen());
        values.put(DBHelper.COL_NH_THUONG_HIEU, nh.getThuongHieu());
        values.put(DBHelper.COL_NH_GIA, nh.getGia());
        values.put(DBHelper.COL_NH_DUNG_TICH, nh.getDungTich());
        values.put(DBHelper.COL_NH_GIOI_TINH, nh.getGioiTinh());
        values.put(DBHelper.COL_NH_MO_TA, nh.getMoTa());
        return values;
    }
}
