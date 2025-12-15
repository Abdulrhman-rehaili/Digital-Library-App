package com.example.chat;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity11 extends AppCompatActivity {
    DbAdmain db;
    public EditText newuser, newpassword;
    private Button registerButton;
    private TextView loginTextView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main11);

        db = new DbAdmain(this);


        newuser = findViewById(R.id.newadmin);
        newpassword = findViewById(R.id.newpasswordadmin);

        registerButton = findViewById(R.id.registerButtonad);
        loginTextView = findViewById(R.id.loginTextView);
    }
    public void Registring(View view) {



        String user = newuser.getText().toString();
        String pass = newpassword.getText().toString();
        boolean checkacount = db.Checkpassword(user, pass);

        if(user.equals("")||pass.equals("")) {
            Toast.makeText(MainActivity11.this, "Please Enter All The Fields", Toast.LENGTH_SHORT).show();

        } else  if(checkacount == false) { //////////Insert
            boolean res = db.addAdmain1( user, pass);
            if (res == true) {
                Toast.makeText(MainActivity11.this, "Registration successful", Toast.LENGTH_SHORT).show();

                Intent log = new Intent(MainActivity11.this, MainActivity.class);
                startActivity(log);


                newuser.setText("");
                newpassword.setText("");
            } else {
                Toast.makeText(this, "Filed Register", Toast.LENGTH_LONG).show();
            }
        }else{
            Toast.makeText(this, "User Already exists! ", Toast.LENGTH_LONG).show();
        }



    }
}