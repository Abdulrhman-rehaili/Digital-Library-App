package com.example.chat;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;

public class DbManager  extends SQLiteOpenHelper
{
    private static final String dbname="bookManage.db";

    public DbManager( Context context)
    {
        super(context, dbname, null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db)
    {
        String qty="create table book (id integer primary key autoincrement, title text, authorName text, description text, SAR text)";
        db.execSQL(qty);

        String qty2="create table user (id integer primary key autoincrement, email text, name text, password text)";
        db.execSQL(qty2);

    }


    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion)
    {
        db.execSQL("DROP TABLE IF EXISTS book");
        onCreate(db);

        db.execSQL("DROP TABLE IF EXISTS user");
        onCreate(db);
    }
   ///Insert User

    public boolean addUser(String p1,String p2, String p3)
    {
        SQLiteDatabase db = this.getWritableDatabase() ;

        ContentValues cv = new ContentValues();
        cv.put("email",p1);
        cv.put("name",p2);
        cv.put("password",p3);


        long res = db.insert("user",null,cv);

        if(res==-1)
            return false;
        else
            return true;
    }

   /////////////////////////////////////////
    public boolean addRecoord(String p1,String p2, String p3,String p4)
    {
        SQLiteDatabase db = this.getWritableDatabase() ;

        ContentValues cv = new ContentValues();
        cv.put("title",p1);
        cv.put("authorName",p2);
        cv.put("description",p3);
        cv.put("SAR",p4);

        long res = db.insert("book",null,cv);

        if(res==-1)
            return false;
        else
            return true;
    }
    public ArrayList getAllrecord(){
        ArrayList arrayList = new ArrayList();

        SQLiteDatabase db = this.getReadableDatabase();


        Cursor res = db.rawQuery("select * from book",null);

        res.moveToFirst();

        while(res.isAfterLast() == false){

            String t1 = res.getString(0);
            String t2 = res.getString(1);
            String  t3 = res.getString(2);
            String  t4 = res.getString(3);
            String  t5 = res.getString(4);


            arrayList.add(t1+"- Title: "+t2+"- Author Name: "+t3+"- Description: "+t4+"SAR: "+t5);
            res.moveToNext();
        }
        return arrayList;
    }
    public boolean updateInformation(String id,String p1, String p2,String p3,String p4){
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues cv = new ContentValues();
        cv.put("id",id);
        cv.put("title",p1);
        cv.put("authorName",p2);
        cv.put("description",p3);
        cv.put("SAR",p4);


        db.update("book",cv,"id = ?",new String[]{id});
        return true;

    }
    public Integer DeleteInformation(String id){
        SQLiteDatabase db = this.getWritableDatabase();

        return db.delete("book","id = ?",new String[]{id});

    }

}
