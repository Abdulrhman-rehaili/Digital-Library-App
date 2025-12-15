package com.example.chat;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import java.util.List;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.ListView;
import java.util.ArrayList;


public class MainActivity9 extends AppCompatActivity {

    private List<String> dataList;
    private ArrayAdapter<String> adapter;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main9);

        EditText editTextSearch = findViewById(R.id.editTextSearch);
        ListView listView = findViewById(R.id.listView);

        dataList = new ArrayList<>();
        // Add your strings to the list
        dataList.add("INFORMATION TECHNOLOGY AND ITS APPLICATION IN BUSINESS");
        dataList.add("Information Technology a Textbook of Class 9 Paperback");
        dataList.add("Introduction to Information Technology");
        dataList.add("Career Paths: Information Technology");
        dataList.add("Interact with Information Technology");
        dataList.add("Information Technology in a Global Society Solutions");
        dataList.add("Design of Technology-Enhanced Learning: Integrating");



        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, dataList);
        listView.setAdapter(adapter);

        // Set item click listener for the ListView
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                // Get the selected item from the list
                String selectedItem = dataList.get(position);

                // Check the selected item and take appropriate action
                if ("INFORMATION TECHNOLOGY AND ITS APPLICATION IN BUSINESS".equals(selectedItem)) {
                    // Start a new activity for Apple
                    Intent intent = new Intent(MainActivity9.this, MainActivity5.class);
                    startActivity(intent);
                } else if ("Information Technology a Textbook of Class 9 Paperback".equals(selectedItem)) {
                    // Start a new activity for Banana
                    Intent intent = new Intent(MainActivity9.this, MainActivity6.class);
                    startActivity(intent);
                } else if ("Introduction to Information Technology".equals(selectedItem)) {
                    // Start a new activity for Banana
                    Intent intent = new Intent(MainActivity9.this, MainActivity7.class);
                    startActivity(intent);
                }else if ("Career Paths: Information Technology".equals(selectedItem)) {
                    // Start a new activity for Banana
                    Intent intent = new Intent(MainActivity9.this, MainActivity7.class);
                    startActivity(intent);
                }else
                    showToast("Selected: " + selectedItem);
                }

        });

        editTextSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                // Not used in this example
            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                // Check if the entered text is "Apple"
                if (charSequence.toString().equalsIgnoreCase("INFORMATION TECHNOLOGY AND ITS APPLICATION IN BUSINESS")) {
                    // Start a new activity
                    Intent intent = new Intent(MainActivity9.this, MainActivity5.class);
                    startActivity(intent);
                }if (charSequence.toString().equalsIgnoreCase("Information Technology a Textbook of Class 9 Paperback")) {
                    // Start a new activity
                    Intent intent = new Intent(MainActivity9.this, MainActivity6.class);
                    startActivity(intent);
                }if (charSequence.toString().equalsIgnoreCase("Introduction to Information Technology")) {
                    // Start a new activity
                    Intent intent = new Intent(MainActivity9.this, MainActivity7.class);
                    startActivity(intent);
                }if (charSequence.toString().equalsIgnoreCase("Career Paths: Information Technology")) {
                    // Start a new activity
                    Intent intent = new Intent(MainActivity9.this, MainActivity8.class);
                    startActivity(intent);
                }

                // Update the list based on the user's input
                adapter.getFilter().filter(charSequence);
            }

            @Override
            public void afterTextChanged(Editable editable) {

            }
        });
    }

    private void showToast(String message) {
        // Implement your showToast method here
        // You can use Toast.makeText() or any other method to display a message
    }
}