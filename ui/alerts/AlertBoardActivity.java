package com.um.projectmad.ui.alerts;

import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.chip.ChipGroup;
import com.um.projectmad.R;
import com.um.projectmad.data.model.HazardCategory;

public class AlertBoardActivity extends AppCompatActivity {

    private AlertBoardViewModel viewModel;
    private AlertAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_alert_board);

        TextView tvBanner = findViewById(R.id.tvStatusBanner);
        TextView tvWeather = findViewById(R.id.tvWeatherSummary);
        ProgressBar progressBar = findViewById(R.id.progressAlerts);
        ChipGroup chipGroup = findViewById(R.id.chipGroupCategories);
        RecyclerView recyclerView = findViewById(R.id.rvAlerts);

        adapter = new AlertAdapter();
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        viewModel = new ViewModelProvider(this).get(AlertBoardViewModel.class);

        viewModel.getHighestStatusBanner().observe(this, tvBanner::setText);
        viewModel.getWeatherSummary().observe(this, tvWeather::setText);
        viewModel.isLoading().observe(this, isLoading ->
                progressBar.setVisibility(Boolean.TRUE.equals(isLoading) ? View.VISIBLE : View.GONE));
        viewModel.getVisibleAlerts().observe(this, adapter::submitList);
        viewModel.getErrorMessage().observe(this, err -> {
            if (err != null) {
                Toast.makeText(this, err, Toast.LENGTH_SHORT).show();
            }
        });

        chipGroup.setOnCheckedStateChangeListener((group, checkedIds) -> {
            if (checkedIds.isEmpty()) {
                viewModel.setCampusOnly(false);
                viewModel.setCategoryFilter(null);
                return;
            }
            int id = checkedIds.get(0);
            if (id == R.id.chipCampus) {
                viewModel.setCampusOnly(true);
                viewModel.setCategoryFilter(null);
            } else if (id == R.id.chipFlood) {
                viewModel.setCampusOnly(false);
                viewModel.setCategoryFilter(HazardCategory.FLASH_FLOOD);
            } else if (id == R.id.chipRain) {
                viewModel.setCampusOnly(false);
                viewModel.setCategoryFilter(HazardCategory.HEAVY_RAIN);
            } else if (id == R.id.chipStorm) {
                viewModel.setCampusOnly(false);
                viewModel.setCategoryFilter(HazardCategory.THUNDERSTORM);
            } else if (id == R.id.chipHaze) {
                viewModel.setCampusOnly(false);
                viewModel.setCategoryFilter(HazardCategory.HAZE);
            } else if (id == R.id.chipHeat) {
                viewModel.setCampusOnly(false);
                viewModel.setCategoryFilter(HazardCategory.EXTREME_HEAT);
            } else {
                viewModel.setCampusOnly(false);
                viewModel.setCategoryFilter(null);
            }
        });

        viewModel.loadAlerts();
    }
}