package com.example.sharedpreferences;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // UI elements
    private EditText editTextNote;
    private TextView textViewDisplay;

    // Preference file name and key constant
    private static final String PREF_NAME = "MySharedPrefs";
    private static final String KEY_NOTE = "user_note";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Connect UI components with layout IDs
        editTextNote = findViewById(R.id.editTextNote);
        textViewDisplay = findViewById(R.id.textViewDisplay);
        Button btnSave = findViewById(R.id.btnSave);
        Button btnLoad = findViewById(R.id.btnLoad);
        Button btnClear = findViewById(R.id.btnClear);

        // Button click listeners
        btnSave.setOnClickListener(v -> savePreference());
        btnLoad.setOnClickListener(v -> loadPreference());
        btnClear.setOnClickListener(v -> clearPreference());

        // Automatically load saved data when app opens
        loadPreference();
    }

    // Save data to SharedPreferences
    private void savePreference() {
        String textToSave = editTextNote.getText().toString().trim();

        if (textToSave.isEmpty()) {
            Toast.makeText(this, "Please enter some text", Toast.LENGTH_SHORT).show();
            return;
        }

        SharedPreferences sharedPreferences = getSharedPreferences(PREF_NAME, MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString(KEY_NOTE, textToSave);
        editor.apply(); // Saves data asynchronously

        Toast.makeText(this, "Data Saved Successfully!", Toast.LENGTH_SHORT).show();
        loadPreference();
    }

    // Load data from SharedPreferences
    private void loadPreference() {
        SharedPreferences sharedPreferences = getSharedPreferences(PREF_NAME, MODE_PRIVATE);
        String savedText = sharedPreferences.getString(KEY_NOTE, "No saved data found.");

        textViewDisplay.setText(String.format("Saved Data: %s", savedText));
    }

    // Clear data from SharedPreferences
    private void clearPreference() {
        SharedPreferences sharedPreferences = getSharedPreferences(PREF_NAME, MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.clear();
        editor.apply();

        editTextNote.setText("");
        Toast.makeText(this, "Data Cleared!", Toast.LENGTH_SHORT).show();
        loadPreference();
    }
}
