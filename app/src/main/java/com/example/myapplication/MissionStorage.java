package com.example.myapplication;

import android.content.Context;
import android.content.SharedPreferences;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

public class MissionStorage {

    private SharedPreferences prefs;
    private static final String KEY = "missions";

    public MissionStorage(Context context) {
        prefs = context.getSharedPreferences("TripMissions", Context.MODE_PRIVATE);
    }

    public void saveMissions(ArrayList<MissionModel> list) {
        JSONArray arr = new JSONArray();
        try {
            for (MissionModel m : list) {
                JSONObject obj = new JSONObject();
                obj.put("title", m.getTitle());
                obj.put("date", m.getDate());
                obj.put("difficulty", m.getDifficulty());
                obj.put("types", m.getTypes());
                obj.put("guide", m.isRequiresGuide());
                obj.put("completed", m.isCompleted());
                arr.put(obj);
            }
        } catch (Exception e) { }

        prefs.edit().putString(KEY, arr.toString()).apply();
    }

    public ArrayList<MissionModel> loadMissions() {
        ArrayList<MissionModel> list = new ArrayList<>();

        try {
            String stored = prefs.getString(KEY, "[]");
            JSONArray arr = new JSONArray(stored);

            for (int i = 0; i < arr.length(); i++) {
                JSONObject o = arr.getJSONObject(i);

                list.add(new MissionModel(
                        o.getString("title"),
                        o.getString("date"),
                        o.getString("difficulty"),
                        o.getString("types"),
                        o.getBoolean("guide"),
                        o.getBoolean("completed")
                ));
            }
        } catch (JSONException e) { }

        return list;
    }
}
