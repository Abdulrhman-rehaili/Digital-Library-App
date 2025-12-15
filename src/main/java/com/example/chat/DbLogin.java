package com.example.chat;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;

public class DbLogin extends SQLiteOpenHelper {
    private static final String dbname = "userInformation.db";

    public DbLogin(Context context) {
        super(context, dbname, null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        String qty = "create table user (id integer primary key autoincrement, email text, name text, password text)";
        db.execSQL(qty);

    }


    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS user");
        onCreate(db);
    }
    ///Insert User

    public boolean addUser(String p1, String p2, String p3) {
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues cv = new ContentValues();
        cv.put("email", p1);
        cv.put("name", p2);
        cv.put("password", p3);


        long res = db.insert("user", null, cv);

        if (res == -1)
            return false;
        else
            return true;
    }

    /////////////////////////////////////////

    ////////////////////////Check user name and email

    public Boolean checkusernameandemail(String email, String name) {
        SQLiteDatabase db = this.getWritableDatabase();
        Cursor cursor = db.rawQuery("Select * from user where name = ? and email = ? ", new String[]{name, email});
        if (cursor.getCount() > 0)
            return
                    true;
        else
            return
                    false;
    }

    //////////////////Check user name snd password
    public boolean checkpassword(String name, String password) {
        SQLiteDatabase db = this.getWritableDatabase();
        Cursor cursor = db.rawQuery("Select * from user where name = ? and password = ?", new String[]{name, password});

        if (cursor.getCount() > 0)
            return
                    true;
        else
            return
                    false;

    }
}
