package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.ImageButton;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    EditText searchField;
    ImageButton btnAdd, btnStats;

    MissionAdapter adapter;
    ArrayList<MissionModel> missions = new ArrayList<>();
    MissionStorage storage;

    @Override
    protected void onResume() {
        super.onResume();
        loadMissions();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerMissions);
        searchField = findViewById(R.id.searchField);

        btnAdd = findViewById(R.id.btnAdd);
        btnStats = findViewById(R.id.btnStats);

        storage = new MissionStorage(this);
        loadMissions();

        btnAdd.setOnClickListener(v -> {
            Intent i = new Intent(MainActivity.this, AddMissionActivity.class);
            startActivity(i);
        });

        btnStats.setOnClickListener(v -> {
            Intent i = new Intent(MainActivity.this, StatisticsActivity.class);
            startActivity(i);
        });

        searchField.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterMissions(s.toString());
            }

            @Override public void afterTextChanged(Editable s) {}
        });
    }

    private void loadMissions() {
        missions = storage.loadMissions();

        adapter = new MissionAdapter(missions, this);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);
    }

    private void filterMissions(String text) {
        ArrayList<MissionModel> filtered = new ArrayList<>();

        for (MissionModel m : missions) {
            if (m.getTitle().toLowerCase().contains(text.toLowerCase())) {
                filtered.add(m);
            }
        }

        adapter = new MissionAdapter(filtered, this);
        recyclerView.setAdapter(adapter);
    }
}
