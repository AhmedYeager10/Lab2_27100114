package com.example.listycity;

import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    ListView cityListView;
    Button addCityButton, deleteCityButton;

    ArrayList<String> cityList;
    ArrayAdapter<String> cityAdapter;

    int selectedIndex = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        cityListView = findViewById(R.id.cityListView);
        addCityButton = findViewById(R.id.addCityButton);
        deleteCityButton = findViewById(R.id.deleteCityButton);

        // Initial cities
        cityList = new ArrayList<>();
        cityList.add("Edmonton");
        cityList.add("Calgary");
        cityList.add("Vancouver");
        cityList.add("Toronto");

        cityAdapter = new ArrayAdapter<>(
                this,
                R.layout.content,
                R.id.cityText,
                cityList
        );

        cityListView.setAdapter(cityAdapter);

        // Select city
        cityListView.setOnItemClickListener((parent, view, position, id) -> {
            selectedIndex = position;
            Toast.makeText(this,
                    "Selected: " + cityList.get(position),
                    Toast.LENGTH_SHORT).show();
        });

        // Add city
        addCityButton.setOnClickListener(v -> showAddCityDialog());

        // Delete city
        deleteCityButton.setOnClickListener(v -> {
            if (selectedIndex != -1) {
                cityList.remove(selectedIndex);
                cityAdapter.notifyDataSetChanged();
                selectedIndex = -1;
            } else {
                Toast.makeText(this,
                        "Please select a city first",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void showAddCityDialog() {
        EditText input = new EditText(this);
        input.setHint("Enter city name");

        new AlertDialog.Builder(this)
                .setTitle("Add City")
                .setView(input)
                .setPositiveButton("CONFIRM", (dialog, which) -> {
                    String cityName = input.getText().toString().trim();
                    if (!cityName.isEmpty()) {
                        cityList.add(cityName);
                        cityAdapter.notifyDataSetChanged();
                    }
                })
                .setNegativeButton("CANCEL", null)
                .show();
    }
}