package com.um.projectmad.ui.alerts;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.um.projectmad.data.model.HazardAlert;
import com.um.projectmad.data.model.HazardCategory;
import com.um.projectmad.data.repository.AlertRepository;

import java.util.ArrayList;
import java.util.List;

public class AlertBoardViewModel extends ViewModel {

    private final AlertRepository repository = new AlertRepository();

    private final MutableLiveData<List<HazardAlert>> visibleAlerts = new MutableLiveData<>(new ArrayList<>());
    private final MutableLiveData<String> weatherSummary = new MutableLiveData<>("Loading weather...");
    private final MutableLiveData<String> highestStatusBanner = new MutableLiveData<>("STATUS: NORMAL");
    private final MutableLiveData<Boolean> loading = new MutableLiveData<>(false);
    private final MutableLiveData<String> errorMessage = new MutableLiveData<>(null);

    private List<HazardAlert> allAlerts = new ArrayList<>();
    private HazardCategory activeCategory = null; // null = All categories
    private boolean campusOnly = false;

    public LiveData<List<HazardAlert>> getVisibleAlerts() { return visibleAlerts; }
    public LiveData<String> getWeatherSummary() { return weatherSummary; }
    public LiveData<String> getHighestStatusBanner() { return highestStatusBanner; }
    public LiveData<Boolean> isLoading() { return loading; }
    public LiveData<String> getErrorMessage() { return errorMessage; }

    public void loadAlerts() {
        loading.setValue(true);
        errorMessage.setValue(null);

        repository.fetchAlerts(new AlertRepository.AlertCallback() {
            @Override
            public void onSuccess(List<HazardAlert> alerts, String summary) {
                allAlerts = alerts;
                weatherSummary.setValue(summary);
                updateBanner(alerts);
                applyFilters();
                loading.setValue(false);
            }

            @Override
            public void onError(String message) {
                errorMessage.setValue(message);
                loading.setValue(false);
            }
        });
    }

    public void setCategoryFilter(HazardCategory category) {
        this.activeCategory = category;
        applyFilters();
    }

    public void setCampusOnly(boolean campusOnly) {
        this.campusOnly = campusOnly;
        applyFilters();
    }

    private void updateBanner(List<HazardAlert> alerts) {
        if (alerts == null || alerts.isEmpty()) {
            highestStatusBanner.setValue("STATUS: CLEAR — NO ACTIVE HAZARDS");
            return;
        }
        HazardAlert top = alerts.get(0);
        highestStatusBanner.setValue("STATUS: " + top.getLevel().getLabel().toUpperCase() + " — " + top.getCategory().getLabel());
    }

    private void applyFilters() {
        List<HazardAlert> filtered = new ArrayList<>();
        for (HazardAlert alert : allAlerts) {
            boolean matchesCategory = (activeCategory == null || alert.getCategory() == activeCategory);
            boolean matchesCampus = (!campusOnly || alert.isCampusOfficial());
            if (matchesCategory && matchesCampus) {
                filtered.add(alert);
            }
        }
        visibleAlerts.setValue(filtered);
    }
}