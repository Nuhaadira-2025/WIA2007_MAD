package com.um.projectmad.data.model;

public enum HazardLevel {
    LOW(1, "Advisory"),
    MODERATE(2, "Watch"),
    HIGH(3, "Warning"),
    CRITICAL(4, "Emergency");

    private final int rank;
    private final String label;

    HazardLevel(int rank, String label) {
        this.rank = rank;
        this.label = label;
    }

    public int getRank() {
        return rank;
    }

    public String getLabel() {
        return label;
    }
}
