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

public class EditMissionActivity extends AppCompatActivity {

    EditText edtTitle, edtDate;
    RadioGroup difficultyGroup;
    CheckBox cbAdventure, cbFood, cbCulture, cbShopping;
    Switch switchGuide;
    Button btnPickDate, btnUpdate, btnDelete;

    MissionStorage storage;
    ArrayList<MissionModel> missions;
    int index;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_mission);

        edtTitle     = findViewById(R.id.edtTitleEdit);
        edtDate      = findViewById(R.id.edtDateEdit);
        difficultyGroup = findViewById(R.id.difficultyGroupEdit);

        cbAdventure  = findViewById(R.id.cbAdventureEdit);
        cbFood       = findViewById(R.id.cbFoodEdit);
        cbCulture    = findViewById(R.id.cbCultureEdit);
        cbShopping   = findViewById(R.id.cbShoppingEdit);

        switchGuide  = findViewById(R.id.switchGuideEdit);
        btnPickDate  = findViewById(R.id.btnPickDateEdit);
        btnUpdate    = findViewById(R.id.btnUpdate);
        btnDelete    = findViewById(R.id.btnDelete);

        storage = new MissionStorage(this);
        missions = storage.loadMissions();

        index = getIntent().getIntExtra("index", -1);
        if (index == -1) {
            finish();
            return;
        }

        loadMission();

        btnPickDate.setOnClickListener(v -> showDatePicker());
        btnUpdate.setOnClickListener(v -> updateMission());
        btnDelete.setOnClickListener(v -> deleteMission());
    }

    private void loadMission() {
        MissionModel m = missions.get(index);

        edtTitle.setText(m.getTitle());
        edtDate.setText(m.getDate());

        switch (m.getDifficulty()) {
            case "Easy":
                ((RadioButton) findViewById(R.id.rbEasyEdit)).setChecked(true);
                break;
            case "Medium":
                ((RadioButton) findViewById(R.id.rbMediumEdit)).setChecked(true);
                break;
            case "Hard":
                ((RadioButton) findViewById(R.id.rbHardEdit)).setChecked(true);
                break;
        }

        String types = m.getTypes();
        cbAdventure.setChecked(types.contains("Adventure"));
        cbFood.setChecked(types.contains("Food"));
        cbCulture.setChecked(types.contains("Culture"));
        cbShopping.setChecked(types.contains("Shopping"));

        switchGuide.setChecked(m.isRequiresGuide());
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

    private void updateMission() {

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
            Toast.makeText(this, "Select at least one type", Toast.LENGTH_SHORT).show();
            return;
        }

        boolean needsGuide = switchGuide.isChecked();

        MissionModel updated = new MissionModel(
                title,
                date,
                difficulty,
                types.toString().trim(),
                needsGuide,
                missions.get(index).isCompleted()
        );

        missions.set(index, updated);
        storage.saveMissions(missions);

        Toast.makeText(this, "Mission Updated", Toast.LENGTH_SHORT).show();
        finish();
    }

    private void deleteMission() {
        missions.remove(index);
        storage.saveMissions(missions);

        Toast.makeText(this, "Mission Deleted", Toast.LENGTH_SHORT).show();
        finish();
    }
}
