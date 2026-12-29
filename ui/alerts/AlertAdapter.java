package com.um.projectmad.ui.alerts;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.um.projectmad.R;
import com.um.projectmad.data.model.HazardAlert;

import java.util.ArrayList;
import java.util.List;

public class AlertAdapter extends RecyclerView.Adapter<AlertAdapter.AlertViewHolder> {

    private final List<HazardAlert> items = new ArrayList<>();

    public void submitList(List<HazardAlert> newItems) {
        items.clear();
        if (newItems != null) {
            items.addAll(newItems);
        }
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public AlertViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_hazard_alert, parent, false);
        return new AlertViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AlertViewHolder holder, int position) {
        HazardAlert alert = items.get(position);

        String tag = alert.isCampusOfficial() ? "[CAMPUS] " : "";
        holder.tvLevel.setText(tag + alert.getLevel().getLabel().toUpperCase());
        holder.tvCategory.setText(alert.getCategory().getLabel());
        holder.tvTitle.setText(alert.getTitle());
        holder.tvLocation.setText(alert.getLocation() + " · " + alert.getSource());
        holder.tvDescription.setText(alert.getDescription());
        holder.tvSafety.setText("Safety: " + alert.getSafetyGuidance());

        int badgeColor;
        switch (alert.getLevel()) {
            case CRITICAL:
                badgeColor = Color.parseColor("#B71C1C");
                break;
            case HIGH:
                badgeColor = Color.parseColor("#D84315");
                break;
            case MODERATE:
                badgeColor = Color.parseColor("#EF6C00");
                break;
            default:
                badgeColor = Color.parseColor("#2E7D32");
                break;
        }
        holder.tvLevel.setTextColor(badgeColor);
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class AlertViewHolder extends RecyclerView.ViewHolder {
        TextView tvLevel, tvCategory, tvTitle, tvLocation, tvDescription, tvSafety;

        AlertViewHolder(@NonNull View itemView) {
            super(itemView);
            tvLevel = itemView.findViewById(R.id.tvLevel);
            tvCategory = itemView.findViewById(R.id.tvCategory);
            tvTitle = itemView.findViewById(R.id.tvTitle);
            tvLocation = itemView.findViewById(R.id.tvLocation);
            tvDescription = itemView.findViewById(R.id.tvDescription);
            tvSafety = itemView.findViewById(R.id.tvSafety);
        }
    }
}
