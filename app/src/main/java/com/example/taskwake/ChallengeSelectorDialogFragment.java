package com.example.taskwake;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RadioButton;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.DialogFragment;

public class ChallengeSelectorDialogFragment extends DialogFragment {
    private static final String ARG_SELECTED = "selected";

    public static ChallengeSelectorDialogFragment newInstance(String selected) {
        ChallengeSelectorDialogFragment f = new ChallengeSelectorDialogFragment();
        Bundle b = new Bundle();
        b.putString(ARG_SELECTED, selected);
        f.setArguments(b);
        return f;
    }

    @NonNull
    @Override
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        View view = LayoutInflater.from(getContext()).inflate(R.layout.dialog_challenge_selector, null, false);
        AlertDialog.Builder b = new AlertDialog.Builder(requireContext());
        b.setView(view)
                .setPositiveButton("Submit", (dialog, which) -> {
                    String choice = getChecked(view);
                    if (getActivity() instanceof EditAlarmActivity) {
                        ((EditAlarmActivity) getActivity()).onChallengeSelected(choice);
                    }
                })
                .setNegativeButton("Cancel", null);
        return b.create();
    }

    private String getChecked(View v) {
        int[] ids = new int[]{R.id.opt_math, R.id.opt_tap, R.id.opt_color, R.id.opt_typing, R.id.opt_shake, R.id.opt_none};
        String[] names = new String[]{"Math", "Tap", "Color", "Typing", "Shake", "None"};
        for (int i = 0; i < ids.length; i++) {
            RadioButton rb = v.findViewById(ids[i]);
            if (rb.isChecked()) return names[i];
        }
        return "None";
    }
}


