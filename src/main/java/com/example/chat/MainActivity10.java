package com.example.chat;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import java.util.ArrayList;

public class MainActivity10 extends AppCompatActivity {
    DbManager db;
    EditText t1,t2,t3,t4,t5;
    ListView lst;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main10);
        db = new DbManager(this);

        t1=(EditText) findViewById(R.id.t1);
        t2=(EditText) findViewById(R.id.t2);
        t3=(EditText) findViewById(R.id.t3);
        t4=(EditText) findViewById(R.id.t4);
        t5=(EditText) findViewById(R.id.t5);

        lst =(ListView) findViewById(R.id.lst);

        showInformation();
    }

    public void addRecord(View view)
    {


        boolean res =  db.addRecoord(t1.getText().toString(),t2.getText().toString(),t3.getText().toString(),t5.getText().toString());

        if(res == true) {
            Toast.makeText(this, "Done Add Book", Toast.LENGTH_LONG).show();
            t1.setText("");
            t2.setText("");
            t3.setText("");
            t5.setText("");

            showInformation();
        }else{
            Toast.makeText(this,"Filed Add",Toast.LENGTH_LONG).show();
        }
    }
    public void showInformation(){
        ArrayList<String> listInformation =  db.getAllrecord();
        ArrayAdapter arrayAdapter = new ArrayAdapter(this, android.R.layout.simple_list_item_1,listInformation);


        lst.setAdapter(arrayAdapter);

    }


    public void Update(View view) {

        boolean res = db.updateInformation(t4.getText().toString(),t1.getText().toString(),t2.getText().toString(),t3.getText().toString(),t5.getText().toString());


        if(res == true){
            Toast.makeText(this,"Done Update Book",Toast.LENGTH_SHORT).show();
            t1.setText("");
            t2.setText("");
            t3.setText("");
            t4.setText("");
            t5.setText("");

            showInformation();
        }else{
            Toast.makeText(this,"Filed Update Book",Toast.LENGTH_SHORT).show();

        }
    }

    public void btnDeelte(View view) {
        int res = db.DeleteInformation(t4.getText().toString());



        if(res > 0){
            Toast.makeText(this,"Done Delete Book",Toast.LENGTH_SHORT).show();
            t4.setText("");
            showInformation();
        }else
            Toast.makeText(this,"Filed Delete Book",Toast.LENGTH_SHORT).show();

    }
}