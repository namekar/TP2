package com.example.tp2remake;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.TextView;

public class ClicActivity extends AppCompatActivity {

    private TextView clicText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_clic); // Link XML layout

        clicText = findViewById(R.id.clicText);

        // Retrieve the message from the Intent, if any
        String message = getIntent().getStringExtra("user_message");
        if (message != null && !message.isEmpty()) {
            clicText.setText(message);
        } else {
            clicText.setText("Bonjour !"); // Default message
        }
    }
}
