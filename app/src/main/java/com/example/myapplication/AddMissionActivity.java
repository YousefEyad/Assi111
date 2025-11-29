package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Switch;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.Calendar;

public class AddMissionActivity extends AppCompatActivity {

    EditText edtTitle, edtDate;
    RadioGroup difficultyGroup;
    CheckBox cbAdventure, cbFood, cbCulture, cbShopping;
    Switch switchGuide;
    Button btnPickDate, btnSave;

    MissionStorage storage;
    ArrayList<MissionModel> missions;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_mission);

        edtTitle     = findViewById(R.id.edtTitle);
        edtDate      = findViewById(R.id.edtDate);
        difficultyGroup = findViewById(R.id.difficultyGroup);

        cbAdventure  = findViewById(R.id.cbAdventure);
        cbFood       = findViewById(R.id.cbFood);
        cbCulture    = findViewById(R.id.cbCulture);
        cbShopping   = findViewById(R.id.cbShopping);

        switchGuide  = findViewById(R.id.switchGuide);
        btnPickDate  = findViewById(R.id.btnPickDate);
        btnSave      = findViewById(R.id.btnSave);

        storage = new MissionStorage(this);
        missions = storage.loadMissions();

        btnPickDate.setOnClickListener(v -> showDatePicker());

        btnSave.setOnClickListener(v -> saveMission());
    }

    private void showDatePicker() {
        Calendar c = Calendar.getInstance();
        int y = c.get(Calendar.YEAR);
        int m = c.get(Calendar.MONTH);
        int d = c.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog dp = new DatePickerDialog(
                this,
                (DatePicker datePicker, int year, int month, int day) ->
                        edtDate.setText(day + "/" + (month + 1) + "/" + year),
                y, m, d
        );
        dp.show();
    }

    private void saveMission() {

        String title = edtTitle.getText().toString().trim();
        if (title.isEmpty()) {
            edtTitle.setError("Enter title");
            return;
        }

        String date = edtDate.getText().toString().trim();
        if (date.isEmpty()) {
            edtDate.setError("Pick date");
            return;
        }

        int selectedId = difficultyGroup.getCheckedRadioButtonId();
        if (selectedId == -1) {
            Toast.makeText(this, "Select difficulty", Toast.LENGTH_SHORT).show();
            return;
        }
        RadioButton selected = findViewById(selectedId);
        String difficulty = selected.getText().toString();

        StringBuilder types = new StringBuilder();

        if (cbAdventure.isChecked()) types.append("Adventure ");
        if (cbFood.isChecked())      types.append("Food ");
        if (cbCulture.isChecked())   types.append("Culture ");
        if (cbShopping.isChecked())  types.append("Shopping ");

        if (types.toString().isEmpty()) {
            Toast.makeText(this, "Select at least one mission type", Toast.LENGTH_SHORT).show();
            return;
        }

        boolean needsGuide = switchGuide.isChecked();

        MissionModel model = new MissionModel(
                title,
                date,
                difficulty,
                types.toString().trim(),
                needsGuide,
                false
        );

        missions.add(model);
        storage.saveMissions(missions);

        Toast.makeText(this, "Mission Added", Toast.LENGTH_SHORT).show();
        finish();
    }
}
