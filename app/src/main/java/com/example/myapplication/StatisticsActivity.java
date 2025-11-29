package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.TextView;

import java.util.ArrayList;

public class StatisticsActivity extends AppCompatActivity {

    TextView totalCount, completedCount, pendingCount;
    TextView easyCount, mediumCount, hardCount, popularCategory;

    MissionStorage storage;
    ArrayList<MissionModel> missions;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.statistics_activity);

        totalCount = findViewById(R.id.totalCount);
        completedCount = findViewById(R.id.completedCount);
        pendingCount = findViewById(R.id.pendingCount);
        easyCount = findViewById(R.id.easyCount);
        mediumCount = findViewById(R.id.mediumCount);
        hardCount = findViewById(R.id.hardCount);
        popularCategory = findViewById(R.id.popularCategory);

        storage = new MissionStorage(this);
        missions = storage.loadMissions();

        calculateStats();
    }

    private void calculateStats() {
        int total = missions.size();
        int completed = 0;
        int easy = 0, medium = 0, hard = 0;

        int adv = 0, food = 0, culture = 0, shopping = 0;

        for (MissionModel m : missions) {

            if (m.isCompleted()) completed++;

            switch (m.getDifficulty()) {
                case "Easy": easy++; break;
                case "Medium": medium++; break;
                case "Hard": hard++; break;
            }

            String t = m.getTypes();
            if (t.contains("Adventure")) adv++;
            if (t.contains("Food")) food++;
            if (t.contains("Culture")) culture++;
            if (t.contains("Shopping")) shopping++;
        }

        totalCount.setText("Total Missions: " + total);
        completedCount.setText("Completed: " + completed);
        pendingCount.setText("Pending: " + (total - completed));

        easyCount.setText("Easy: " + easy);
        mediumCount.setText("Medium: " + medium);
        hardCount.setText("Hard: " + hard);

        int max = Math.max(Math.max(adv, food), Math.max(culture, shopping));
        String popular = "None";

        if (max > 0) {
            if (adv == max) popular = "Adventure";
            else if (food == max) popular = "Food";
            else if (culture == max) popular = "Culture";
            else if (shopping == max) popular = "Shopping";
        }

        popularCategory.setText("Most Popular Category: " + popular);
    }
}
