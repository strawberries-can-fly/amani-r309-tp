package com.example.amani;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "MainActivityLifecycle";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Log.d(TAG, "onCreate called");

        // Hello World requirement: assign message with student info via findViewById
        TextView tvHelloWorld = findViewById(R.id.tvHelloWorld);
        tvHelloWorld.setText("Amani Ben Amor\nClasse : B2\nR309 Programmation Événementielle");

        // Navigation buttons with Lambda event listeners
        Button btnForm = findViewById(R.id.btnForm);
        Button btnSwapGame = findViewById(R.id.btnSwapGame);
        Button btnWizardColor = findViewById(R.id.btnWizardColor);
        Button btnBlockingDemo = findViewById(R.id.btnBlockingDemo);

        btnForm.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, FormActivity.class);
            startActivity(intent);
        });

        btnSwapGame.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, SwapGameActivity.class);
            startActivity(intent);
        });

        btnWizardColor.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, WizardColorActivity.class);
            startActivity(intent);
        });

        btnBlockingDemo.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, BlockingDemoActivity.class);
            startActivity(intent);
        });
    }

    @Override
    protected void onStart() {
        super.onStart();
        Log.d(TAG, "onStart called");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d(TAG, "onResume called");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.d(TAG, "onPause called");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.d(TAG, "onStop called");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d(TAG, "onDestroy called");
    }
}
