package com.um.projectmad.data.repository;

import com.um.projectmad.data.model.HazardAlert;
import com.um.projectmad.data.model.HazardCategory;
import com.um.projectmad.data.model.HazardLevel;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class AlertRepository {

    public interface AlertCallback {
        void onSuccess(List<HazardAlert> alerts, String weatherSummary);
        void onError(String message);
    }

    public void fetchAlerts(AlertCallback callback) {
        // Replace with Retrofit / Firestore / Weather API integration once endpoints are finalized.
        try {
            long now = System.currentTimeMillis();
            List<HazardAlert> items = new ArrayList<>();

            items.add(new HazardAlert(
                    "ALT-01",
                    "Flash Flood Risk Near Low-Lying Roads",
                    HazardCategory.FLASH_FLOOD,
                    HazardLevel.HIGH,
                    "UM Campus Perimeter & Drain Routes",
                    "Continuous downpour may cause localized ponding and blocked drainage.",
                    "Avoid driving or walking through moving water; use elevated walkways.",
                    "Weather Feed + Campus Ops",
                    now - 15 * 60 * 1000L,
                    false
            ));

            items.add(new HazardAlert(
                    "ALT-02",
                    "Exam Hall Relocation Notice",
                    HazardCategory.CAMPUS_ALERT,
                    HazardLevel.MODERATE,
                    "Faculty Blocks A–C",
                    "Administrator-issued campus advisory due to severe storm forecast.",
                    "Check your faculty portal for updated room assignments.",
                    "Campus Admin",
                    now - 30 * 60 * 1000L,
                    true
            ));

            items.add(new HazardAlert(
                    "ALT-03",
                    "Unhealthy Air Quality Advisory",
                    HazardCategory.HAZE,
                    HazardLevel.MODERATE,
                    "Klang Valley / Campus",
                    "API readings trending upward with reduced visibility.",
                    "Wear a fitted mask outdoors and limit prolonged strenuous activity.",
                    "Environment Feed",
                    now - 2 * 60 * 60 * 1000L,
                    false
            ));

            items.add(new HazardAlert(
                    "ALT-04",
                    "Afternoon Heat Stress Advisory",
                    HazardCategory.EXTREME_HEAT,
                    HazardLevel.LOW,
                    "Open Fields & Sports Complex",
                    "Temperatures projected above 35°C between 1:00 PM and 4:00 PM.",
                    "Hydrate regularly and seek shaded rest areas.",
                    "Met Weather",
                    now - 4 * 60 * 60 * 1000L,
                    false
            ));

            // Highest severity first, then newest
            Collections.sort(items, Comparator
                    .comparingInt((HazardAlert a) -> a.getLevel().getRank()).reversed()
                    .thenComparingLong(HazardAlert::getUpdatedAtEpochMs).reversed());

            callback.onSuccess(items, "31°C · Heavy Rain Watch · Wind 24 km/h");
        } catch (Exception e) {
            callback.onError("Unable to load hazard alerts.");
        }
    }
}
