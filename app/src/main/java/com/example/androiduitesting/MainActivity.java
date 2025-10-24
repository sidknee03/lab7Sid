package com.example.androiduitesting;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private ArrayList<String> cities;
    private ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Views (IDs must match the tests)
        Button addBtn = findViewById(R.id.button_add);
        Button clearBtn = findViewById(R.id.button_clear);
        Button confirmBtn = findViewById(R.id.button_confirm);
        EditText nameInput = findViewById(R.id.editText_name);
        ListView cityList = findViewById(R.id.city_list);

        // Data + adapter
        cities = new ArrayList<>();
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, cities);
        cityList.setAdapter(adapter);

        // Add city: test does click(button_add) -> typeText(editText_name) -> click(button_confirm)
        addBtn.setOnClickListener(v -> {
            // no-op: test just needs this button to exist; input happens in the EditText
        });

        // Confirm adds the text to list
        confirmBtn.setOnClickListener(v -> {
            String name = nameInput.getText().toString().trim();
            if (!name.isEmpty()) {
                cities.add(name);
                adapter.notifyDataSetChanged();
                nameInput.setText("");
            }
        });

        // Clear all
        clearBtn.setOnClickListener(v -> {
            cities.clear();
            adapter.notifyDataSetChanged();
        });

        // *** LAB 7 requirement: click a city -> open ShowActivity with the name ***
        cityList.setOnItemClickListener((parent, view, position, id) -> {
            String selectedCity = cities.get(position);
            Intent intent = new Intent(MainActivity.this, ShowActivity.class);
            intent.putExtra("city_name", selectedCity);
            startActivity(intent);
        });
    }
}
