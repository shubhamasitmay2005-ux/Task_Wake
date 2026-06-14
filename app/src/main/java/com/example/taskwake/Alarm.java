package com.example.taskwake;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity
public class Alarm {
    @PrimaryKey(autoGenerate = true)
    public long id;

    public int hour; // 0-23
    public int minute; // 0-59

    public boolean enabled;
    public String repeatDays; // e.g., "SMTWTFS" or "-MTWTF-"
    public String label;
    public String soundUri; // optional string uri
    public String challenge; // legacy
    public String dismissChallengeType; // None, Math, Tap, Color, Typing, Shake
    public boolean snoozeEnabled;
}


