package com.example.taskwake;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class SleepReportFragment extends Fragment {
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_sleep_report, container, false);
        TextView duration = view.findViewById(R.id.text_duration);
        view.findViewById(R.id.btn_track).setOnClickListener(v -> {
            startActivity(new Intent(requireContext(), SleepTrackActivity.class));
        });
        new Thread(() -> {
            SleepRecord latest = AppDatabase.getInstance(requireContext()).sleepRecordDao().getLatest();
            if (latest != null && latest.endTimeMillis != null) {
                long d = latest.endTimeMillis - latest.startTimeMillis;
                final String hrs = formatDuration(d);
                requireActivity().runOnUiThread(() -> duration.setText(hrs));
            }
        }).start();
        return view;
    }

    private String formatDuration(long ms) {
        long totalSec = ms / 1000;
        long h = totalSec / 3600;
        long m = (totalSec % 3600) / 60;
        return h + "h " + m + "m";
    }
}


