package com.example.chat;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
//Display all Book
public class MainActivity4 extends AppCompatActivity {

    ImageView bookCover,bookCover2,bookCover3,bookCover4;
    TextView  bookTitle,bookAuthor,bookDescription;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main4);

        Library library = new Library();

        Book book = new Book(1,"CASHFLOW QUADRANT",3,true,5,6,true,1,1,R.drawable.one_1);
        Book book2 = new Book(2,3,4,true,5,7,true,1,1,R.drawable.two_2);
        Book book3 = new Book(3,2,3,true,5,6,true,1,1,R.drawable.three_3);
        Book book4 = new Book(3,2,3,true,5,6,true,1,1,R.drawable.four_4);



        ImageView bookCover = findViewById(R.id.bookCover);
        ImageView bookCover2 = findViewById(R.id.bookCover2);
        ImageView bookCover3 = findViewById(R.id.bookCover3);
        ImageView bookCover4 = findViewById(R.id.bookCover4);

      //  TextView bookAuthor = findViewById(R.id.bookAuthor);
       // TextView bookDescription = findViewById(R.id.bookDescription);

        bookCover.setImageResource((Integer) book.getCoverResourceId());

       /* bookAuthor.setText("Author: " + book.getAuthorName());
        bookDescription.setText(book.getDescription().toString());*/
        //Book1
        bookCover.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent show1 = new Intent(MainActivity4.this,MainActivity5.class);
                startActivity(show1);
            }
        });
        //Book 2
        bookCover2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent show2 = new Intent(MainActivity4.this,MainActivity6.class);
                startActivity(show2);
            }
        });
       //Book 3
        bookCover3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent show3 = new Intent(MainActivity4.this,MainActivity7.class);
                startActivity(show3);
            }
        });
        //Book 4
        bookCover4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent show4 = new Intent(MainActivity4.this,MainActivity8.class);
                startActivity(show4);
            }
        });


    }
}