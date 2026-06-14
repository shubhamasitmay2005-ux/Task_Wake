package com.example.taskwake;

import android.app.TimePickerDialog;
import android.os.Bundle;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.TimePicker;

import androidx.appcompat.app.AppCompatActivity;

public class EditAlarmActivity extends AppCompatActivity {
    private int hour = 7;
    private int minute = 0;
    private boolean snooze = true;
    private String challenge = "None";
    private long alarmId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_alarm);

        TextView time = findViewById(R.id.text_time);
        TextView challengeText = findViewById(R.id.text_challenge);
        Switch snoozeSwitch = findViewById(R.id.switch_snooze);
        alarmId = getIntent().getLongExtra("alarmId", -1);
        if (alarmId != -1) {
            new Thread(() -> {
                Alarm a = AppDatabase.getInstance(this).alarmDao().getByIdSync(alarmId);
                if (a != null) {
                    hour = a.hour; minute = a.minute; snooze = a.snoozeEnabled; challenge = a.dismissChallengeType != null ? a.dismissChallengeType : (a.challenge != null ? a.challenge : "None");
                    runOnUiThread(() -> {
                        snoozeSwitch.setChecked(snooze);
                        updateTimeText(time);
                    });
                }
            }).start();
        }
        findViewById(R.id.row_time).setOnClickListener(v -> showTimePicker(time));
        findViewById(R.id.row_challenge).setOnClickListener(v -> {
            ChallengeSelectorDialogFragment.newInstance(challenge).show(getSupportFragmentManager(), "challenge");
        });
        findViewById(R.id.btn_cancel).setOnClickListener(v -> finish());
        findViewById(R.id.btn_save).setOnClickListener(v -> save());

        snoozeSwitch.setChecked(snooze);
        updateTimeText(time);
        updateChallengeText(challengeText);
    }

    private void showTimePicker(TextView time) {
        TimePickerDialog dialog = new TimePickerDialog(this, new TimePickerDialog.OnTimeSetListener() {
            @Override
            public void onTimeSet(TimePicker view, int hourOfDay, int minuteOfHour) {
                hour = hourOfDay;
                minute = minuteOfHour;
                updateTimeText(time);
            }
        }, hour, minute, false);
        dialog.show();
    }

    private void updateTimeText(TextView time) {
        int h12 = hour % 12; if (h12 == 0) h12 = 12;
        String ampm = hour < 12 ? "AM" : "PM";
        time.setText(h12 + ":" + String.format("%02d", minute) + " " + ampm);
    }

    public void onChallengeSelected(String type) {
        this.challenge = type;
        TextView challengeText = findViewById(R.id.text_challenge);
        updateChallengeText(challengeText);
    }

    private void updateChallengeText(TextView tv) {
        if (tv == null) return;
        if ("None".equals(challenge)) {
            tv.setText("Dismiss Challenge: None");
        } else {
            tv.setText("Dismiss Challenge: " + challenge);
        }
    }

    private void save() {
        new Thread(() -> {
            AlarmDao dao = AppDatabase.getInstance(this).alarmDao();
            Alarm a = (alarmId != -1) ? dao.getByIdSync(alarmId) : new Alarm();
            a.hour = hour;
            a.minute = minute;
            a.enabled = true;
            a.repeatDays = "SMTWTFS";
            a.label = "Alarm";
            a.dismissChallengeType = challenge;
            a.snoozeEnabled = true;
            if (alarmId == -1) {
                long id = dao.insert(a);
                a.id = id;
            } else {
                dao.update(a);
            }
            AlarmScheduler.schedule(this, a);
            runOnUiThread(this::finish);
        }).start();
    }
}


