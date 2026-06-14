package com.example.taskwake;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.MediaPlayer;
import android.net.Uri;

public class RingtonePlayer {
    private MediaPlayer player;

    public void start(Context context, String uriString) {
        stop();
        try {
            Uri uri = uriString == null ? Uri.parse("android.resource://" + context.getPackageName() + "/raw/" + "notification") : Uri.parse(uriString);
        } catch (Exception ignore) {}
        player = MediaPlayer.create(context, android.provider.Settings.System.DEFAULT_ALARM_ALERT_URI);
        if (player != null) {
            player.setLooping(true);
            player.start();
        }
    }

    public void stop() {
        if (player != null) {
            try { player.stop(); } catch (Exception ignored) {}
            try { player.release(); } catch (Exception ignored) {}
            player = null;
        }
    }
}


