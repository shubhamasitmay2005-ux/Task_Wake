package com.example.taskwake;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class SleepTrackActivity extends AppCompatActivity {
    private long recordId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sleep_track);

        TextView info = findViewById(R.id.text_info);
        Button quit = findViewById(R.id.btn_quit);

        new Thread(() -> {
            SleepRecord r = new SleepRecord();
            r.startTimeMillis = System.currentTimeMillis();
            recordId = AppDatabase.getInstance(this).sleepRecordDao().insert(r);
        }).start();

        quit.setOnClickListener(v -> finishAndSave());
    }

    private void finishAndSave() {
        new Thread(() -> {
            SleepRecordDao dao = AppDatabase.getInstance(this).sleepRecordDao();
            SleepRecord latest = dao.getLatest();
            if (latest != null && latest.endTimeMillis == null) {
                latest.endTimeMillis = System.currentTimeMillis();
                dao.update(latest);
            }
            runOnUiThread(this::finish);
        }).start();
    }
}


