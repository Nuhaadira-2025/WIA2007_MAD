package com.um.projectmad.data.model;

public class HazardAlert {
    private final String id;
    private final String title;
    private final HazardCategory category;
    private final HazardLevel level;
    private final String location;
    private final String description;
    private final String safetyGuidance;
    private final String source; // e.g., "MetMalaysia", "Campus Admin"
    private final long updatedAtEpochMs;
    private final boolean campusOfficial;

    public HazardAlert(
            String id,
            String title,
            HazardCategory category,
            HazardLevel level,
            String location,
            String description,
            String safetyGuidance,
            String source,
            long updatedAtEpochMs,
            boolean campusOfficial
    ) {
        this.id = id;
        this.title = title;
        this.category = category;
        this.level = level;
        this.location = location;
        this.description = description;
        this.safetyGuidance = safetyGuidance;
        this.source = source;
        this.updatedAtEpochMs = updatedAtEpochMs;
        this.campusOfficial = campusOfficial;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public HazardCategory getCategory() { return category; }
    public HazardLevel getLevel() { return level; }
    public String getLocation() { return location; }
    public String getDescription() { return description; }
    public String getSafetyGuidance() { return safetyGuidance; }
    public String getSource() { return source; }
    public long getUpdatedAtEpochMs() { return updatedAtEpochMs; }
    public boolean isCampusOfficial() { return campusOfficial; }
}