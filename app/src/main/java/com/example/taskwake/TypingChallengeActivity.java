package com.example.taskwake;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class TypingChallengeActivity extends AppCompatActivity {
    private String sentence;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_typing_challenge);

        TextView prompt = findViewById(R.id.text_prompt);
        EditText input = findViewById(R.id.edit_input);
        Button check = findViewById(R.id.btn_check);

        sentence = randomSentence();
        prompt.setText(sentence);

        check.setOnClickListener(v -> {
            if (sentence.equals(input.getText().toString())) {
                finishAll();
            } else {
                input.setError("Text does not match");
            }
        });
    }

    private void finishAll() {
        // stop ringtone by finishing ring activity as well
        finish();
    }

    private String randomSentence() {
        String[] s = new String[]{
                "The essence of TaskWake is never to snooze your dreams away.",
                "Discipline is choosing what you want now over what you want most.",
                "Early risers own the quiet hours that shape the day.",
                "Small habits compound into remarkable mornings."};
        return s[new Random().nextInt(s.length)];
    }
}


