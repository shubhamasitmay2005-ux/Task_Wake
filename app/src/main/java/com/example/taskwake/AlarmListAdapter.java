package com.example.taskwake;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.Switch;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;

public class AlarmListAdapter extends ListAdapter<Alarm, AlarmListAdapter.VH> {

    protected AlarmListAdapter() {
        super(DIFF);
    }

    private static final DiffUtil.ItemCallback<Alarm> DIFF = new DiffUtil.ItemCallback<Alarm>() {
        @Override
        public boolean areItemsTheSame(@NonNull Alarm oldItem, @NonNull Alarm newItem) {
            return oldItem.id == newItem.id;
        }

        @Override
        public boolean areContentsTheSame(@NonNull Alarm oldItem, @NonNull Alarm newItem) {
            return oldItem.hour == newItem.hour && oldItem.minute == newItem.minute &&
                    oldItem.enabled == newItem.enabled &&
                    safeEquals(oldItem.repeatDays, newItem.repeatDays);
        }
    };

    private static boolean safeEquals(String a, String b) {
        if (a == null) return b == null;
        return a.equals(b);
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_alarm, parent, false);
        return new VH(view);
    }

    @Override
    public void onBindViewHolder(@NonNull VH holder, int position) {
        Alarm alarm = getItem(position);
        holder.time.setText(String.format("%d:%02d %s",
                to12Hour(alarm.hour), alarm.minute, alarm.hour < 12 ? "AM" : "PM"));
        holder.days.setText(alarm.repeatDays == null ? "SMTWTFS" : alarm.repeatDays);
        holder.enabled.setOnCheckedChangeListener(null);
        holder.enabled.setChecked(alarm.enabled);
        holder.enabled.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                alarm.enabled = isChecked;
                new Thread(() -> {
                    AppDatabase db = AppDatabase.getInstance(buttonView.getContext());
                    db.alarmDao().update(alarm);
                    if (isChecked) {
                        AlarmScheduler.schedule(buttonView.getContext(), alarm);
                    } else {
                        AlarmScheduler.cancel(buttonView.getContext(), alarm.id);
                    }
                }).start();
            }
        });

        holder.itemView.setOnClickListener(v -> {
            android.content.Intent i = new android.content.Intent(v.getContext(), EditAlarmActivity.class);
            i.putExtra("alarmId", alarm.id);
            v.getContext().startActivity(i);
        });
    }

    private int to12Hour(int hour24) {
        int h = hour24 % 12;
        return h == 0 ? 12 : h;
    }

    static class VH extends RecyclerView.ViewHolder {
        TextView time;
        TextView days;
        Switch enabled;
        VH(@NonNull View itemView) {
            super(itemView);
            time = itemView.findViewById(R.id.text_time);
            days = itemView.findViewById(R.id.text_days);
            enabled = itemView.findViewById(R.id.switch_enabled);
        }
    }
}


