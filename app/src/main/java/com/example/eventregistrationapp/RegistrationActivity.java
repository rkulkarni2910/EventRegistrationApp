package com.example.eventregistrationapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class RegistrationActivity extends AppCompatActivity {

    private EditText nameEditText;
    private EditText emailEditText;
    private Spinner eventTypeSpinner;
    private Button registerButton;
    private TextView errorTextView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registration);

        // Initialize views
        nameEditText = findViewById(R.id.nameEditText);
        emailEditText = findViewById(R.id.emailEditText);
        eventTypeSpinner = findViewById(R.id.eventTypeSpinner);
        registerButton = findViewById(R.id.registerButton);
        errorTextView = findViewById(R.id.errorTextView);

        // Setup spinner
        setupSpinner();

        // Set click listener
        registerButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                validateAndRegister();
            }
        });
    }

    private void setupSpinner() {
        String[] eventTypes = {"Select Event Type", "Workshop", "Seminar", "Hackathon"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, eventTypes);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        eventTypeSpinner.setAdapter(adapter);
    }

    private void validateAndRegister() {
        String name = nameEditText.getText().toString().trim();
        String email = emailEditText.getText().toString().trim();
        String eventType = eventTypeSpinner.getSelectedItem().toString();

        // Reset error
        errorTextView.setText("");

        // Validate name
        if (name.isEmpty()) {
            errorTextView.setText("Please enter your full name");
            return;
        }

        // Validate email
        if (email.isEmpty() || !email.contains("@") || (!email.endsWith(".com") && !email.endsWith(".edu"))) {
            errorTextView.setText("Please enter a valid email ending with .com or .edu");
            return;
        }

        // Validate event type
        if (eventType.equals("Select Event Type")) {
            errorTextView.setText("Please select an event type");
            return;
        }

        // If all valid, go to confirmation
        Intent intent = new Intent(this, ConfirmationActivity.class);
        intent.putExtra("NAME", name);
        intent.putExtra("EVENT_TYPE", eventType);
        startActivity(intent);
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("NAME", nameEditText.getText().toString());
        outState.putString("EMAIL", emailEditText.getText().toString());
        outState.putInt("SPINNER_POS", eventTypeSpinner.getSelectedItemPosition());
    }

    @Override
    protected void onRestoreInstanceState(Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        nameEditText.setText(savedInstanceState.getString("NAME", ""));
        emailEditText.setText(savedInstanceState.getString("EMAIL", ""));
        eventTypeSpinner.setSelection(savedInstanceState.getInt("SPINNER_POS", 0));
    }
}