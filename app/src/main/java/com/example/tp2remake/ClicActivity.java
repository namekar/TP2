package com.example.tp2remake;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.TextView;

public class ClicActivity extends AppCompatActivity {

    private TextView clicText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_clic); 

        clicText = findViewById(R.id.clicText);

        
        String message = getIntent().getStringExtra("user_message");
        if (message != null && !message.isEmpty()) {
            clicText.setText(message);
        } else {
            clicText.setText("Bonjour !");
        }
    }
}
