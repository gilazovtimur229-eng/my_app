package com.example.myapp;

import android.app.Activity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        final EditText input = findViewById(R.id.nameInput);
        final Button button = findViewById(R.id.mainButton);
        final TextView result = findViewById(R.id.resultText);

        button.setOnClickListener(v -> {
            String text = input.getText().toString().trim();
            if (text.isEmpty()) {
                result.setText("Сначала что-нибудь напиши 🙂");
            } else {
                result.setText("Ты написал: " + text);
            }
        });
    }
}
