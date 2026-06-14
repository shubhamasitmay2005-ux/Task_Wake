package com.example.taskwake;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity
public class SleepRecord {
    @PrimaryKey(autoGenerate = true)
    public long id;

    public long startTimeMillis;
    public Long endTimeMillis; // nullable until finished
}


