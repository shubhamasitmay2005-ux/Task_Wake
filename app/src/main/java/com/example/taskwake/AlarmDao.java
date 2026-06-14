package com.example.taskwake;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface AlarmDao {
    @Query("SELECT * FROM Alarm ORDER BY hour, minute")
    LiveData<List<Alarm>> getAll();

    @Query("SELECT * FROM Alarm WHERE id = :id")
    Alarm getByIdSync(long id);

    @Insert
    long insert(Alarm alarm);

    @Update
    void update(Alarm alarm);

    @Delete
    void delete(Alarm alarm);
}


