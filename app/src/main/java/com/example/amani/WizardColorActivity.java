package com.example.amani;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class WizardColorActivity extends AppCompatActivity {

    private View colorPreview;
    private TextView tvRgbValues;
    private SeekBar sbRed, sbGreen, sbBlue;
    private Button btnColorize, btnGoColorActivity;

    private int red = 0, green = 0, blue = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_wizard_color);

        colorPreview = findViewById(R.id.colorPreview);
        tvRgbValues = findViewById(R.id.tvRgbValues);
        sbRed = findViewById(R.id.sbRed);
        sbGreen = findViewById(R.id.sbGreen);
        sbBlue = findViewById(R.id.sbBlue);
        btnColorize = findViewById(R.id.btnColorize);
        btnGoColorActivity = findViewById(R.id.btnGoColorActivity);

        SeekBar.OnSeekBarChangeListener colorChangeListener = new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                red = sbRed.getProgress();
                green = sbGreen.getProgress();
                blue = sbBlue.getProgress();

                updateColor();
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {}

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {}
        };

        sbRed.setOnSeekBarChangeListener(colorChangeListener);
        sbGreen.setOnSeekBarChangeListener(colorChangeListener);
        sbBlue.setOnSeekBarChangeListener(colorChangeListener);

        btnColorize.setOnClickListener(v -> {
            Toast.makeText(this, "Élément coloré avec R:" + red + " G:" + green + " B:" + blue + " (Amani B2)", Toast.LENGTH_SHORT).show();
        });

        btnGoColorActivity.setOnClickListener(v -> {
            Intent intent = new Intent(WizardColorActivity.this, ColorActivity.class);
            intent.putExtra("EXTRA_R", red);
            intent.putExtra("EXTRA_G", green);
            intent.putExtra("EXTRA_B", blue);
            startActivity(intent);
        });

        updateColor();
    }

    private void updateColor() {
        int currentColor = Color.rgb(red, green, blue);
        colorPreview.setBackgroundColor(currentColor);
        tvRgbValues.setText("R: " + red + ", G: " + green + ", B: " + blue);
    }
}
