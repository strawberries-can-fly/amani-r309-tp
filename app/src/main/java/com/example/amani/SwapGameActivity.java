package com.example.amani;

import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class SwapGameActivity extends AppCompatActivity {

    private LinearLayout rootLayout;
    private TextView tvTitle, tvInstruction, tvTimer;
    private Button btnLeft, btnRight, btnStartGame;

    private Handler handler = new Handler(Looper.getMainLooper());
    private Runnable timerRunnable;

    private int timeLeft = 10;
    private boolean isGameRunning = false;
    private boolean isLeftSide = true; // current position
    private boolean targetLeftSide = true; // target position to win
    private boolean isFrozen = false;
    private long lastSwapTime = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_swap_game);

        rootLayout = findViewById(R.id.rootLayout);
        tvTitle = findViewById(R.id.tvTitle);
        tvInstruction = findViewById(R.id.tvInstruction);
        tvTimer = findViewById(R.id.tvTimer);
        btnLeft = findViewById(R.id.btnLeft);
        btnRight = findViewById(R.id.btnRight);
        btnStartGame = findViewById(R.id.btnStartGame);

        // Initially disable swap buttons until game starts
        setSwapButtonsEnabled(false);

        btnStartGame.setOnClickListener(v -> startGame());

        btnLeft.setOnClickListener(v -> {
            if (isGameRunning && !isFrozen) {
                isLeftSide = true;
                lastSwapTime = System.currentTimeMillis();
                updatePageVisuals();
            }
        });

        btnRight.setOnClickListener(v -> {
            if (isGameRunning && !isFrozen) {
                isLeftSide = false;
                lastSwapTime = System.currentTimeMillis();
                updatePageVisuals();
            }
        });
    }

    private void startGame() {
        isGameRunning = true;
        timeLeft = 10;
        isFrozen = false;
        lastSwapTime = System.currentTimeMillis();
        btnStartGame.setVisibility(View.GONE);
        setSwapButtonsEnabled(true);
        rootLayout.setBackgroundColor(Color.WHITE);

        // Random target assignment (Left or Right)
        Random random = new Random();
        targetLeftSide = random.nextBoolean();
        String targetName = targetLeftSide ? "GAUCHE" : "DROITE";

        // Popup for 3 seconds indicating target
        new AlertDialog.Builder(this)
                .setTitle("Objectif SwapGame")
                .setMessage("Pour gagner, vous devez finir sur la pseudo-page : " + targetName + " !\n(Amani B2)")
                .setCancelable(false)
                .show();

        handler.postDelayed(() -> {
            // Dismiss dialog automatically after 3 seconds or user can proceed
            // We can also let it auto dismiss or keep playing
        }, 3000);

        tvInstruction.setText("Objectif : Être à " + targetName);

        // Countdown timer using Handler
        timerRunnable = new Runnable() {
            @Override
            public void run() {
                if (!isGameRunning) return;

                timeLeft--;
                tvTimer.setText("Temps : " + timeLeft + "s");

                // After 5 seconds, timer text/visibility disappears as requested in spec
                if (timeLeft <= 5) {
                    tvTimer.setVisibility(View.INVISIBLE);
                }

                // Check inactivity freeze (if no swap made in last 2 seconds)
                long timeSinceLastSwap = System.currentTimeMillis() - lastSwapTime;
                if (!isFrozen && timeSinceLastSwap > 2000 && timeLeft > 2) {
                    triggerFreeze();
                }

                if (timeLeft > 0) {
                    handler.postDelayed(this, 1000);
                } else {
                    endGame();
                }
            }
        };

        handler.postDelayed(timerRunnable, 1000);
    }

    private void triggerFreeze() {
        isFrozen = true;
        rootLayout.setBackgroundColor(Color.BLACK);
        tvInstruction.setText("FROZEN ! Écran noir (1s)...");

        // Wait 1 second before unfrosting and auto-swapping
        handler.postDelayed(() -> {
            if (!isGameRunning) return;
            isFrozen = false;
            rootLayout.setBackgroundColor(Color.WHITE);
            // Auto swap at end of freeze
            isLeftSide = !isLeftSide;
            lastSwapTime = System.currentTimeMillis();
            updatePageVisuals();
            tvInstruction.setText("Reprise du jeu !");
        }, 1000);
    }

    private void updatePageVisuals() {
        if (isLeftSide) {
            btnLeft.setBackgroundColor(Color.parseColor("#4CAF50")); // Green highlight
            btnRight.setBackgroundColor(Color.parseColor("#6200EE"));
        } else {
            btnLeft.setBackgroundColor(Color.parseColor("#6200EE"));
            btnRight.setBackgroundColor(Color.parseColor("#4CAF50"));
        }
    }

    private void endGame() {
        isGameRunning = false;
        tvTimer.setVisibility(View.VISIBLE);
        setSwapButtonsEnabled(false);
        btnStartGame.setVisibility(View.VISIBLE);

        boolean won = (!isFrozen) && (isLeftSide == targetLeftSide);
        String resultMsg = won ? "VICTOIRE ! Vous étiez sur la bonne page !" : "DÉFAITE ! Mauvaise page ou écran noir à la fin.";

        new AlertDialog.Builder(this)
                .setTitle("Fin de partie")
                .setMessage(resultMsg + "\n\nÉtudiante : Amani Ben Amor (Classe B2)")
                .setPositiveButton("Rejouer", (dialog, which) -> dialog.dismiss())
                .show();

        tvInstruction.setText(resultMsg);
    }

    private void setSwapButtonsEnabled(boolean enabled) {
        btnLeft.setEnabled(enabled);
        btnRight.setEnabled(enabled);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (handler != null && timerRunnable != null) {
            handler.removeCallbacks(timerRunnable);
        }
    }
}
