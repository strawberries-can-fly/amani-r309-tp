package com.example.amani;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class FormActivity extends AppCompatActivity {

    private EditText etName, etMessage;
    private RadioGroup rgColor;
    private RadioButton rbRed, rbBlue;
    private Button btnReset, btnSend;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_form);

        etName = findViewById(R.id.etName);
        etMessage = findViewById(R.id.etMessage);
        rgColor = findViewById(R.id.rgColor);
        rbRed = findViewById(R.id.rbRed);
        rbBlue = findViewById(R.id.rbBlue);
        btnReset = findViewById(R.id.btnReset);
        btnSend = findViewById(R.id.btnSend);

        // Radio buttons event listener to change Send button background color
        rgColor.setOnCheckedChangeListener((group, checkedId) -> {
            if (checkedId == R.id.rbRed) {
                btnSend.setBackgroundColor(Color.RED);
            } else if (checkedId == R.id.rbBlue) {
                btnSend.setBackgroundColor(Color.BLUE);
            }
        });

        // Reset button listener
        btnReset.setOnClickListener(v -> {
            etName.setText("");
            etMessage.setText("");
            rgColor.clearCheck();
            btnSend.setBackgroundColor(Color.parseColor("#6200EE")); // Default purple or gray
        });

        // Send button listener with validation popup
        btnSend.setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            String message = etMessage.getText().toString().trim();

            if (name.isEmpty() || message.isEmpty()) {
                // Show error popup if inputs are empty
                new AlertDialog.Builder(FormActivity.this)
                        .setTitle("Erreur de saisie")
                        .setMessage("Veuillez remplir tous les champs avant d'envoyer ! (Étudiant : Amani Ben Amor - B2)")
                        .setPositiveButton("OK", (dialog, which) -> dialog.dismiss())
                        .show();
            } else {
                // Transmission of data via Intent
                Intent intent = new Intent(FormActivity.this, FormResultActivity.class);
                intent.putExtra("EXTRA_NAME", name);
                intent.putExtra("EXTRA_MESSAGE", message);
                startActivity(intent);
            }
        });
    }
}
