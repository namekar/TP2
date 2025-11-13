package com.example.tp2remake;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import android.view.Gravity;
import android.widget.TextView;
import android.widget.Button;
import android.widget.EditText;

public class MainActivity extends AppCompatActivity {

    private TextView helloText;
    private EditText inputField;
    private Button myButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        helloText = findViewById(R.id.helloText);
        inputField = findViewById(R.id.inputField);
        myButton = findViewById(R.id.myButton);


        helloText.setText("Hello, Android!");
        myButton.setText("Click Me!");


        myButton.setOnClickListener(v -> {
            String message = inputField.getText().toString().trim();

            Intent myIntent = new Intent(MainActivity.this, ClicActivity.class);
            myIntent.putExtra("user_message", message);
            startActivity(myIntent);
        });
    }


    @Override
    protected void onStart() {
        super.onStart();
        showToast("onStart");
    }

    @Override
    protected void onResume() {
        super.onResume();
        showToast("onResume");
    }

    @Override
    protected void onPause() {
        super.onPause();
        showToast("onPause");
    }

    @Override
    protected void onStop() {
        super.onStop();
        showToast("onStop");
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        showToast("onRestart");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        showToast("onDestroy");
    }


    private void showToast(String message) {
        Toast toast = Toast.makeText(this, message, Toast.LENGTH_LONG);
        toast.setGravity(Gravity.CENTER, 0, 0);
        toast.show();
    }
}
