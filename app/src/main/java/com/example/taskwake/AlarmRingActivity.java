package com.example.taskwake;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class AlarmRingActivity extends AppCompatActivity {
    private static final String KEY_SNOOZE_COUNT = "snooze_count";
    private int snoozeCount = 0;
    private long alarmId;
    private RingtonePlayer player = new RingtonePlayer();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_alarm_ring);

        alarmId = getIntent().getLongExtra("alarmId", -1);
        Button snooze = findViewById(R.id.btn_snooze);
        Button stop = findViewById(R.id.btn_stop);

        player.start(this, null);

        snooze.setOnClickListener(v -> {
            if (snoozeCount < 3) {
                snoozeCount++;
                if (snoozeCount >= 3) {
                    snooze.setEnabled(false);
                }
                // schedule 10 minutes later
                new Thread(() -> {
                    Alarm a = AppDatabase.getInstance(this).alarmDao().getByIdSync(alarmId);
                    if (a != null) {
                        a.minute = (a.minute + 10) % 60;
                        if (a.minute < 10) a.hour = (a.hour + 1) % 24;
                        AppDatabase.getInstance(this).alarmDao().update(a);
                        AlarmScheduler.schedule(this, a);
                    }
                }).start();
                player.stop();
                finish();
            }
        });

        stop.setOnClickListener(v -> {
            new Thread(() -> {
                Alarm a = AppDatabase.getInstance(this).alarmDao().getByIdSync(alarmId);
                String type = a != null ? a.dismissChallengeType : "None";
                runOnUiThread(() -> {
                    if ("None".equals(type) || type == null) {
                        player.stop();
                        finish();
                    } else {
                        Intent i = new Intent(this, TypingChallengeActivity.class);
                        i.putExtra("alarmId", alarmId);
                        i.putExtra("challengeType", type);
                        startActivity(i);
                    }
                });
            }).start();
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        player.stop();
    }
}


