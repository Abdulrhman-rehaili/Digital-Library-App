package com.example.chat;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

public class MainActivity8 extends AppCompatActivity {
    ImageView bookCover;
    TextView  bookTitle2,bookAuthor2,bookDescription2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main8);

        Book book4 = new Book(4,"Career Paths: Information Technology","Virginia Evans, Jenny Dooley, Stanley Wright",true,5,6,true,1,150,R.id.bookCover4);
        //Book book5 = new Book(5,2,3,true,5,6,true);
        //Book book6 = new Book(5,2,3,true,5,6,true);


        TextView bookTitle2 = findViewById(R.id.bookTitle2);
        TextView bookAuthor2 = findViewById(R.id.bookAuthor2);
        TextView bookPrice2= findViewById(R.id.bookPrice2);

        //  bookCover.setImageResource((Integer) book2.getCoverResourceId());
        bookTitle2.setText("Title: "+book4.getTitle());
        bookAuthor2.setText("Authors: " + book4.getAuthorName());
        bookPrice2.setText("SAR: "+book4.getPrice());
    }
    public void back_btn(View view) {
        Intent back = new Intent(MainActivity8.this,MainActivity3.class);
        startActivity(back);
    }
}