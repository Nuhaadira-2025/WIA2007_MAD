package com.um.projectmad.data.model;

public enum HazardCategory {
    FLASH_FLOOD("Flash Flood"),
    HEAVY_RAIN("Heavy Rain"),
    THUNDERSTORM("Thunderstorm"),
    HAZE("Haze"),
    EXTREME_HEAT("Extreme Heat"),
    CAMPUS_ALERT("Campus Alert");

    private final String label;

    HazardCategory(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}