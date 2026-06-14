package com.example.taskwake;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

@Dao
public interface SleepRecordDao {
    @Insert
    long insert(SleepRecord record);

    @Update
    void update(SleepRecord record);

    @Query("SELECT * FROM SleepRecord ORDER BY id DESC LIMIT 1")
    SleepRecord getLatest();
}


