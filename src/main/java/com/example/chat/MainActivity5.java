package com.example.chat;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

public class MainActivity5 extends AppCompatActivity {
    ImageView bookCover;
    TextView  bookTitle,bookAuthor,bookDescription;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main5);

        Library library = new Library();



        Book book = new Book(1, "INFORMATION TECHNOLOGY AND ITS APPLICATION IN BUSINESS", " Dr.Anant Kumar Srivastava", true, 5, 6, true, 1,"100", R.drawable.one_1);
        //Book book2 = new Book(2,3,4,true,5,7,true);
        //Book book3= new Book(3,2,3,true,5,6,true);
        //Book book4 = new Book(4,2,3,true,5,6,true);
        //Book book5 = new Book(5,2,3,true,5,6,true);
        //Book book6 = new Book(5,2,3,true,5,6,true);


        ImageView bookCover = findViewById(R.id.bookCover);
        TextView bookTitle = findViewById(R.id.bookTitle);
         TextView bookAuthor = findViewById(R.id.bookAuthor);
        TextView bookPrice = findViewById(R.id.bookPrice);

        bookCover.setImageResource((Integer) book.getCoverResourceId());
        bookTitle.setText("Title: "+book.getTitle());
        bookAuthor.setText("Author: " + book.getAuthorName());
        bookPrice.setText("SAR: "+book.getPrice());

    }

    public void back_btn(View view) {
        Intent back = new Intent(MainActivity5.this,MainActivity3.class);
        startActivity(back);
    }
}