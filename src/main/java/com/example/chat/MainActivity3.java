package com.example.chat;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

public class MainActivity3 extends AppCompatActivity {

    Button butDisplay,butSerch,butExit;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main3);

        Library library = new Library();


         butDisplay =(Button) findViewById(R.id.butDisplay);
         butSerch =(Button) findViewById(R.id.butSerch);
         butExit =(Button) findViewById(R.id.butExit);

        butDisplay.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
               // library.displayAllBooks();
                Intent Dis = new Intent(MainActivity3.this,MainActivity4.class);
                startActivity(Dis);
            }
        });

        butSerch.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent search = new Intent(MainActivity3.this,MainActivity9.class);
                startActivity(search);
            }
        });

        butExit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                moveTaskToBack(true);
                android.os.Process.killProcess(android.os.Process.myPid());
                System.exit(1);
            }
        });
    }
}