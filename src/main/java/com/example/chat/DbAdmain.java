package com.example.chat;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DbAdmain extends SQLiteOpenHelper {
    private static final String dbname = "addminInformation.db";

    public DbAdmain(Context context) {
        super(context, dbname, null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        String qty3 = "create table admain1 (id integer primary key autoincrement, name text, password text)";
        db.execSQL(qty3);

    }


    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS admain1");
        onCreate(db);
    }
    ///Insert User

    public boolean addAdmain1(String p1, String p2) {
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues cv = new ContentValues();
        cv.put("name", p1);
        cv.put("password", p2);



        long res = db.insert("admain1", null, cv);

        if (res == -1)
            return false;
        else
            return true;
    }

    /////////////////////////////////////////

    ////////////////////////Check user name and email



    //////////////////Check user name snd password
    public boolean Checkpassword(String name, String password) {
        SQLiteDatabase db = this.getWritableDatabase();
        Cursor cursor = db.rawQuery("Select * from admain1 where name = ? and password = ?", new String[]{name, password});

        if (cursor.getCount() > 0)
            return
                    true;
        else
            return
                    false;

    }
}

