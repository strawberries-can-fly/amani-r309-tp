package com.example.amani;

import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class SwapGameActivity extends AppCompatActivity {

    private LinearLayout rootLayout;
    private TextView tvInstruction, tvTimer;
    private Button btnLeft, btnRight, btnStartGame;

    private final Handler handler = new Handler(Looper.getMainLooper());
    private Runnable timerRunnable;

    private int timeLeft = 10;
    private boolean isGameRunning = false;
    private boolean isLeftSide = true;
    private boolean targetLeftSide = true;
    private boolean isFrozen = false;
    private long lastSwapTime = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_swap_game);

        rootLayout = findViewById(R.id.rootLayout);
        tvInstruction = findViewById(R.id.tvInstruction);
        tvTimer = findViewById(R.id.tvTimer);
        btnLeft = findViewById(R.id.btnLeft);
        btnRight = findViewById(R.id.btnRight);
        btnStartGame = findViewById(R.id.btnStartGame);

        setSwapButtonsEnabled(false);

        btnStartGame.setOnClickListener(v -> startGame());

        btnLeft.setOnClickListener(v -> {
            if (isGameRunning && !isFrozen) {
                isLeftSide = true;
                lastSwapTime = System.currentTimeMillis();
                updatePageVisuals();
                Toast.makeText(this, "Page GAUCHE selectionnee", Toast.LENGTH_SHORT).show();
            }
        });

        btnRight.setOnClickListener(v -> {
            if (isGameRunning && !isFrozen) {
                isLeftSide = false;
                lastSwapTime = System.currentTimeMillis();
                updatePageVisuals();
                Toast.makeText(this, "Page DROITE selectionnee", Toast.LENGTH_SHORT).show();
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
        tvTimer.setVisibility(View.VISIBLE);

        Random random = new Random();
        targetLeftSide = random.nextBoolean();
        String targetName = targetLeftSide ? "GAUCHE" : "DROITE";

        new AlertDialog.Builder(this)
                .setTitle("Objectif SwapGame")
                .setMessage("Pour gagner, terminez sur la page : " + targetName + " !\n\nSwappez regulierement entre Gauche et Droite pour eviter le freeze (ecran noir apres 2s d'inactivite).\n\n(Amani B2)")
                .setPositiveButton("Commencer", (dialog, which) -> dialog.dismiss())
                .setCancelable(false)
                .show();

        tvInstruction.setText("Objectif : Finir sur " + targetName + " (Swappez !)");

        timerRunnable = new Runnable() {
            @Override
            public void run() {
                if (!isGameRunning) return;

                timeLeft--;
                tvTimer.setText("Temps : " + timeLeft + "s");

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
        tvInstruction.setText("FREEZE ! Inactivite de 2s (ecran noir)...");
        Toast.makeText(this, "Freeze detecte", Toast.LENGTH_SHORT).show();

        handler.postDelayed(() -> {
            if (!isGameRunning) return;
            isFrozen = false;
            rootLayout.setBackgroundColor(Color.WHITE);
            isLeftSide = !isLeftSide;
            lastSwapTime = System.currentTimeMillis();
            updatePageVisuals();
            String targetName = targetLeftSide ? "GAUCHE" : "DROITE";
            tvInstruction.setText("Objectif : " + targetName + " | Reprise !");
        }, 1000);
    }

    private void updatePageVisuals() {
        if (isLeftSide) {
            btnLeft.setBackgroundColor(Color.parseColor("#4CAF50"));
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
        String resultMsg = won ? "VICTOIRE ! Bonne page atteinte !" : "DEFAITE ! Mauvaise page ou ecran noir.";

        new AlertDialog.Builder(this)
                .setTitle("Fin de partie")
                .setMessage(resultMsg + "\n\nEtudiante : Amani Ben Amor (Classe B2)")
                .setPositiveButton("Rejouer", (dialog, which) -> {
                    dialog.dismiss();
                    startGame();
                })
                .setNegativeButton("Menu", (dialog, which) -> {
                    dialog.dismiss();
                    finish();
                })
                .setCancelable(false)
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
