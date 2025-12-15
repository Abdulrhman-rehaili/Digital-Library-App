package com.example.chat;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    DbLogin db;
    DbAdmain db1;
   private EditText usernameEditText, passwordEditText;
    private Button loginButton;
    private TextView registerTextView,registeriTextView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        db=new DbLogin(this);
        db1 = new DbAdmain(this);



        setContentView(R.layout.activity_main);
        usernameEditText = findViewById(R.id.newadmin);
        passwordEditText = findViewById(R.id.newpasswordadmin);
        loginButton = findViewById(R.id.loginButton);
        registerTextView = findViewById(R.id.registerTextView);
        registeriTextView = findViewById(R.id.registeriTextView);


        loginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Perform login logic here


                String user = usernameEditText.getText().toString();
                String pass = passwordEditText.getText().toString();
                // Add your authentication logic here
                Boolean checkuserpass = db.checkpassword(user,pass);
                if(checkuserpass == true) {
                    Toast.makeText(MainActivity.this, "Login successful", Toast.LENGTH_SHORT).show();
                    // Start the main activity or do something else
                    Intent i = new Intent(MainActivity.this,MainActivity3.class);
                    startActivity(i);
                    finish();
                    //Admain page
                }
                   Boolean check = db1.Checkpassword(user,pass);
                 if(check == true){
                    Toast.makeText(MainActivity.this, "Login successful", Toast.LENGTH_SHORT).show();
                    // Start the main activity or do something else
                    Intent i2 = new Intent(MainActivity.this,MainActivity10.class);
                    startActivity(i2);
                    finish();
                }
                else if(!user.equals("") && pass.equals("")){
                    passwordEditText.setError("Password is empty");
                } else if(user.equals("") && !pass.equals("")){
                    usernameEditText.setError("Email is empty");
                }else if(user.equals("")&&pass.equals("")){
                    usernameEditText.setError("Email is empty");
                    passwordEditText.setError("Password is empty");
                }else  {
                        Toast.makeText(MainActivity.this, "Invalid username or password", Toast.LENGTH_SHORT).show();
                        usernameEditText.setText("");
                        passwordEditText.setText("");
                    }

            }
        });
        
        registerTextView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Start the RegisterActivity
                Intent intent = new Intent(MainActivity.this, MainActivity2.class);
                startActivity(intent);
            }
        });
        registeriTextView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Start the RegisterActivity
                Intent intent = new Intent(MainActivity.this, MainActivity11.class);
                startActivity(intent);
            }
        });
    }
}