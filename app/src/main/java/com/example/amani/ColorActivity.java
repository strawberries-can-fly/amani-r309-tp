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
            // Reset inactivity timer on interaction
            resetInactivityTimer();

            String rStr = etRedInput.getText().toString();
            String gStr = etGreenInput.getText().toString();
            String bStr = etBlueInput.getText().toString();

            if (rStr.isEmpty() || gStr.isEmpty() || bStr.isEmpty()) {
                Toast.makeText(this, "Veuillez entrer les 3 valeurs RGB !", Toast.LENGTH_SHORT).show();
                return;
            }

            int redVal = Integer.parseInt(rStr);
            int greenVal = Integer.parseInt(gStr);
            int blueVal = Integer.parseInt(bStr);

            String colorName = getClosestColorName(redVal, greenVal, blueVal);
            Toast.makeText(this, "Couleur la plus proche : " + colorName + " (Amani B2)", Toast.LENGTH_LONG).show();
        });

        btnLightOn.setOnClickListener(v -> {
            // Return to previous screen or restore lights
            finish();
        });
    }

    private void startInactivityTimer() {
        inactivityRunnable = () -> {
            isBlackout = true;
            rootLayoutColor.setBackgroundColor(Color.BLACK);
            btnGetColorName.setVisibility(View.GONE);
            btnLightOn.setVisibility(View.VISIBLE);
            Toast.makeText(WizardColorActivity.class.cast(this), "Inactivité > 30s : Écran noir !", Toast.LENGTH_SHORT).show();
        };
        // 30 seconds inactivity timer
        handler.postDelayed(inactivityRunnable, 30000);
    }

    private void resetInactivityTimer() {
        if (!isBlackout) {
            handler.removeCallbacks(inactivityRunnable);
            startInactivityTimer();
        }
    }

    private String getClosestColorName(int r, int g, int b) {
        if (r > 200 && g < 50 && b < 50) return "Rouge Vif";
        if (r < 50 && g > 200 && b < 50) return "Vert Pur";
        if (r < 50 && g < 50 && b > 200) return "Bleu Profond";
        if (r > 200 && g > 200 && b > 200) return "Blanc";
        if (r < 50 && g < 50 && b < 50) return "Noir";
        if (r > 200 && g > 200 && b < 50) return "Jaune";
        return "Couleur Personnalisée (RGB)";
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
