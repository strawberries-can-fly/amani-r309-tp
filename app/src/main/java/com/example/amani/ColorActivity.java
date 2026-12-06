package com.example.amani;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ColorActivity extends AppCompatActivity {

    private LinearLayout rootLayoutColor;
    private EditText etRedInput, etGreenInput, etBlueInput;
    private Button btnGetColorName, btnLightOn;

    private final Handler handler = new Handler(Looper.getMainLooper());
    private Runnable inactivityRunnable;
    private boolean isBlackout = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_color);

        rootLayoutColor = findViewById(R.id.rootLayoutColor);
        etRedInput = findViewById(R.id.etRedInput);
        etGreenInput = findViewById(R.id.etGreenInput);
        etBlueInput = findViewById(R.id.etBlueInput);
        btnGetColorName = findViewById(R.id.btnGetColorName);
        btnLightOn = findViewById(R.id.btnLightOn);

        // Receive intent values if any
        Intent intent = getIntent();
        int r = intent.getIntExtra("EXTRA_R", 128);
        int g = intent.getIntExtra("EXTRA_G", 128);
        int b = intent.getIntExtra("EXTRA_B", 128);

        etRedInput.setText(String.valueOf(r));
        etGreenInput.setText(String.valueOf(g));
        etBlueInput.setText(String.valueOf(b));

        startInactivityTimer();

        btnGetColorName.setOnClickListener(v -> {
            resetInactivityTimer();

            String rStr = etRedInput.getText().toString();
            String gStr = etGreenInput.getText().toString();
            String bStr = etBlueInput.getText().toString();

            if (rStr.isEmpty() || gStr.isEmpty() || bStr.isEmpty()) {
                Toast.makeText(this, "Veuillez entrer les valeurs RGB !", Toast.LENGTH_SHORT).show();
                return;
            }

            int redVal = Integer.parseInt(rStr);
            int greenVal = Integer.parseInt(gStr);
            int blueVal = Integer.parseInt(bStr);

            String colorName = getClosestColorName(redVal, greenVal, blueVal);
            Toast.makeText(this, "Couleur : " + colorName + " (Amani B2)", Toast.LENGTH_LONG).show();
        });

        btnLightOn.setOnClickListener(v -> finish());
    }

    private void startInactivityTimer() {
        inactivityRunnable = () -> {
            isBlackout = true;
            rootLayoutColor.setBackgroundColor(Color.BLACK);
            btnGetColorName.setVisibility(View.GONE);
            btnLightOn.setVisibility(View.VISIBLE);
            Toast.makeText(this, "Inactivite > 30s : Ecran noir", Toast.LENGTH_SHORT).show();
        };
        handler.postDelayed(inactivityRunnable, 30000);
    }

    private void resetInactivityTimer() {
        if (!isBlackout) {
            handler.removeCallbacks(inactivityRunnable);
            startInactivityTimer();
        }
    }

    private String getClosestColorName(int r, int g, int b) {
        // Precise color naming based on RGB values
        if (r > 220 && g < 50 && b < 50) return "Rouge Vif";
        if (r < 50 && g > 220 && b < 50) return "Vert Pur";
        if (r < 50 && g < 50 && b > 220) return "Bleu Pur";
        if (r > 220 && g > 220 && b > 220) return "Blanc";
        if (r < 30 && g < 30 && b < 30) return "Noir";
        if (r > 220 && g > 220 && b < 50) return "Jaune";
        if (r > 220 && g > 120 && b < 50) return "Orange";
        if (r > 220 && g < 100 && b > 220) return "Rose / Magenta";
        if (r < 100 && g > 150 && b > 150) return "Cyan / Turquoise";
        if (r > 120 && g < 50 && b > 120) return "Violet";
        if (r > 120 && g > 60 && b < 30) return "Marron";
        if (r > 150 && g > 150 && b > 150) return "Gris Clair";
        if (r < 100 && g < 100 && b < 100) return "Gris Foncé";

        // Fallback relative dominance
        if (r >= g && r >= b) return "Rouge Nuancé";
        if (g >= r && g >= b) return "Vert Nuancé";
        return "Bleu Nuancé";
    }

    @Override
    protected void onPause() {
        super.onPause();
        handler.removeCallbacks(inactivityRunnable);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        handler.removeCallbacks(inactivityRunnable);
    }
}
