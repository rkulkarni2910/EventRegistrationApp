package com.example.eventregistrationapp;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ConfirmationActivity extends AppCompatActivity {

    private TextView confirmationText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_confirmation);

        // Initialize view
        confirmationText = findViewById(R.id.confirmationText);

        // Get data from intent
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            String name = extras.getString("NAME");
            String eventType = extras.getString("EVENT_TYPE");

            // Display confirmation message
            displayConfirmation(name, eventType);
        }
    }

    private void displayConfirmation(String name, String eventType) {
        String message = "Thank you, " + name + ", for registering for the " + eventType + ".";
        confirmationText.setText(message);
    }
}