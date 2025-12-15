package com.example.chat;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity2 extends AppCompatActivity {
    DbLogin db;
    public EditText newemail,newuser, newpassword;
    private Button registerButton;
    private TextView loginTextView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);
        db = new DbLogin(this);

        newemail = findViewById(R.id.newemail);
        newuser = findViewById(R.id.newadmin);
        newpassword = findViewById(R.id.newpasswordadmin);

        registerButton = findViewById(R.id.registerButtonad);
        loginTextView = findViewById(R.id.loginTextView);




        loginTextView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Start the LoginActivity
                Intent intent = new Intent(MainActivity2.this, MainActivity.class);
                startActivity(intent);
            }
        });
    }


    public void Registring(View view) {


        String email =  newemail.getText().toString();
        String user = newuser.getText().toString();
        String pass = newpassword.getText().toString();
        boolean checkacount = db.checkusernameandemail(email, user);

        if(email.equals("")||user.equals("")||pass.equals("")) {
            Toast.makeText(MainActivity2.this, "Please Enter All The Fields", Toast.LENGTH_SHORT).show();

        } else  if(checkacount == false) { //////////Insert
            boolean res = db.addUser(email, user, pass);
            if (res == true) {
                Toast.makeText(MainActivity2.this, "Registration successful", Toast.LENGTH_SHORT).show();

                Intent log = new Intent(MainActivity2.this,MainActivity.class);
                startActivity(log);

                newemail.setText("");
                newuser.setText("");
                newpassword.setText("");
            } else {
                Toast.makeText(this, "Filed Register", Toast.LENGTH_LONG).show();
            }
        }else{
            Toast.makeText(this, "User Already exists! ", Toast.LENGTH_LONG).show();
        }



        }
        //////////Insert
    }

