package com.example.codefest.db;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.example.codefest.models.ItemModel;
import com.example.codefest.models.UserModel;

import java.util.ArrayList;

public class DBHelper extends SQLiteOpenHelper {

    private static final String DB_NAME = "codefest.db";
    private static final int DB_VERSION = 1;

    public DBHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE users_tbl(" +
                "user_id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "first_name TEXT, " +
                "last_name TEXT, " +
                "contact TEXT, " +
                "email TEXT UNIQUE, " +
                "password TEXT, " +
                "role TEXT, " +
                "status TEXT, " +
                "image TEXT)");

        db.execSQL("CREATE TABLE items_tbl(" +
                "item_id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "name TEXT, " +
                "description TEXT, " +
                "image TEXT, " +
                "status TEXT, " +
                "created_by INTEGER, " +
                "date_created TEXT)");

        // Seed default admin
        ContentValues cv = new ContentValues();
        cv.put("first_name", "Admin");
        cv.put("last_name", "User");
        cv.put("contact", "0000000000");
        cv.put("email", "admin@gmail.com");
        cv.put("password", "admin1234");
        cv.put("role", "Admin");
        cv.put("status", "Active");
        cv.put("image", "");
        db.insert("users_tbl", null, cv);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS users_tbl");
        db.execSQL("DROP TABLE IF EXISTS items_tbl");
        onCreate(db);
    }

    // ==================== USER METHODS ====================

    public boolean insertUser(String firstName, String lastName, String contact,
                              String email, String password, String role, String status, String image) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("first_name", firstName);
        cv.put("last_name", lastName);
        cv.put("contact", contact);
        cv.put("email", email);
        cv.put("password", password);
        cv.put("role", role);
        cv.put("status", status);
        cv.put("image", image);
        long result = db.insert("users_tbl", null, cv);
        return result != -1;
    }

    public Cursor getUser(String email, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM users_tbl WHERE email = ? AND password = ?",
                new String[]{email, password});
    }

    public boolean checkEmailExists(String email) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM users_tbl WHERE email = ?", new String[]{email});
        boolean exists = cursor.getCount() > 0;
        cursor.close();
        return exists;
    }

    public ArrayList<UserModel> getAllUsers() {
        ArrayList<UserModel> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM users_tbl", null);
        if (cursor.moveToFirst()) {
            do {
                list.add(new UserModel(
                        cursor.getInt(0), cursor.getString(1), cursor.getString(2),
                        cursor.getString(3), cursor.getString(4), cursor.getString(5),
                        cursor.getString(6), cursor.getString(7), cursor.getString(8)));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return list;
    }

    public ArrayList<UserModel> getAllUsersByRole(String role) {
        ArrayList<UserModel> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM users_tbl WHERE role = ?", new String[]{role});
        if (cursor.moveToFirst()) {
            do {
                list.add(new UserModel(
                        cursor.getInt(0), cursor.getString(1), cursor.getString(2),
                        cursor.getString(3), cursor.getString(4), cursor.getString(5),
                        cursor.getString(6), cursor.getString(7), cursor.getString(8)));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return list;
    }

    public boolean updateUserStatus(int userId, String status) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("status", status);
        int result = db.update("users_tbl", cv, "user_id = ?", new String[]{String.valueOf(userId)});
        return result > 0;
    }

    // ==================== ITEM METHODS ====================

    public boolean insertItem(String name, String description, String image,
                              String status, int createdBy, String dateCreated) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("name", name);
        cv.put("description", description);
        cv.put("image", image);
        cv.put("status", status);
        cv.put("created_by", createdBy);
        cv.put("date_created", dateCreated);
        long result = db.insert("items_tbl", null, cv);
        return result != -1;
    }

    public ArrayList<ItemModel> getAllItems() {
        ArrayList<ItemModel> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM items_tbl", null);
        if (cursor.moveToFirst()) {
            do {
                list.add(new ItemModel(
                        cursor.getInt(0), cursor.getString(1), cursor.getString(2),
                        cursor.getString(3), cursor.getString(4), cursor.getInt(5),
                        cursor.getString(6)));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return list;
    }

    public ArrayList<ItemModel> getItemsByUser(int userId) {
        ArrayList<ItemModel> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM items_tbl WHERE created_by = ?",
                new String[]{String.valueOf(userId)});
        if (cursor.moveToFirst()) {
            do {
                list.add(new ItemModel(
                        cursor.getInt(0), cursor.getString(1), cursor.getString(2),
                        cursor.getString(3), cursor.getString(4), cursor.getInt(5),
                        cursor.getString(6)));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return list;
    }

    public boolean updateItemStatus(int itemId, String status) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("status", status);
        int result = db.update("items_tbl", cv, "item_id = ?", new String[]{String.valueOf(itemId)});
        return result > 0;
    }

    public boolean deleteItem(int itemId) {
        SQLiteDatabase db = this.getWritableDatabase();
        int result = db.delete("items_tbl", "item_id = ?", new String[]{String.valueOf(itemId)});
        return result > 0;
    }
}
