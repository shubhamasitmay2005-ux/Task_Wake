package com.example.taskwake;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

public class AlarmReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {
        long alarmId = intent.getLongExtra("alarmId", -1);

        // If tracking sleep, mark end now
        new Thread(() -> {
            SleepRecordDao dao = AppDatabase.getInstance(context).sleepRecordDao();
            SleepRecord latest = dao.getLatest();
            if (latest != null && latest.endTimeMillis == null) {
                latest.endTimeMillis = System.currentTimeMillis();
                dao.update(latest);
            }
        }).start();

        Intent ring = new Intent(context, AlarmRingActivity.class);
        ring.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP);
        ring.putExtra("alarmId", alarmId);
        context.startActivity(ring);
    }
}


