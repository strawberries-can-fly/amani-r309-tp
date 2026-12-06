package com.example.amani;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class FormResultActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_form_result);

        TextView tvResult = findViewById(R.id.tvResult);
        Button btnBack = findViewById(R.id.btnBack);

        // Receive data via Intent
        Intent intent = getIntent();
        String name = intent.getStringExtra("EXTRA_NAME");
        String message = intent.getStringExtra("EXTRA_MESSAGE");

        String resultText = "Données reçues avec succès !\n\n" +
                "Nom : " + name + "\n" +
                "Message : " + message + "\n\n" +
                "Étudiante : Amani Ben Amor (Classe B2)";

        tvResult.setText(resultText);

        btnBack.setOnClickListener(v -> {
            Intent backIntent = new Intent(FormResultActivity.this, MainActivity.class);
            backIntent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(backIntent);
        });
    }
}
