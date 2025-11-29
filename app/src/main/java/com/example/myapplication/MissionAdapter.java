package com.example.myapplication;

import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.Switch;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MissionAdapter extends RecyclerView.Adapter<MissionAdapter.ViewHolder> {

    private ArrayList<MissionModel> list;
    private Context context;

    public MissionAdapter(ArrayList<MissionModel> list, Context context) {
        this.list = list;
        this.context = context;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.item_mission, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder h, int position) {
        MissionModel m = list.get(position);

        h.txtTitle.setText(m.getTitle());
        h.txtDate.setText(m.getDate());
        h.status.setChecked(m.isCompleted());

        h.img.setImageResource(getDifficultyIcon(m.getDifficulty()));

        h.status.setOnCheckedChangeListener((btn, checked) -> {
            m.setCompleted(checked);
            new MissionStorage(context).saveMissions(list);
        });

        h.itemView.setOnClickListener(v -> {
            Intent i = new Intent(context, EditMissionActivity.class);
            i.putExtra("index", position);
            context.startActivity(i);
        });

        h.itemView.setOnLongClickListener(v -> {
            showDeleteDialog(position);
            return true;
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    private int getDifficultyIcon(String d) {
        switch (d) {
            case "Easy": return R.drawable.easy;
            case "Medium": return R.drawable.medium;
            case "Hard": return R.drawable.hard;
        }
        return R.drawable.easy;
    }

    private void showDeleteDialog(int position) {
        new AlertDialog.Builder(context)
                .setTitle("Delete Mission")
                .setMessage("Are you sure you want to delete this mission?")
                .setPositiveButton("Delete", (d, w) -> {
                    list.remove(position);
                    new MissionStorage(context).saveMissions(list);
                    notifyItemRemoved(position);
                    notifyItemRangeChanged(position, list.size());
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView txtTitle, txtDate;
        ImageView img;
        Switch status;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            txtTitle = itemView.findViewById(R.id.txtTitle);
            txtDate = itemView.findViewById(R.id.txtDate);
            img = itemView.findViewById(R.id.imgDifficulty);
            status = itemView.findViewById(R.id.switchStatus);
        }
    }
}
