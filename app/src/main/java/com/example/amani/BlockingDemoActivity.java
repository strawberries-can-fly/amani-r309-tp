package com.example.amani;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class BlockingDemoActivity extends AppCompatActivity {

    private TextView tvStatus;
    private Button btnBlockUi, btnNonBlock;
    private final Handler handler = new Handler(Looper.getMainLooper());

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_blocking_demo);

        tvStatus = findViewById(R.id.tvStatus);
        btnBlockUi = findViewById(R.id.btnBlockUi);
        btnNonBlock = findViewById(R.id.btnNonBlock);

        // BAD PRACTICE: Blocking the UI thread
        btnBlockUi.setOnClickListener(v -> {
            tvStatus.setText("Blocage du Thread UI en cours (5 secondes)... L'application ne répond plus !");
            Toast.makeText(this, "Application gelée...", Toast.LENGTH_SHORT).show();

            try {
                // NEVER DO THIS IN PRODUCTION: Thread.sleep on Main/UI Thread blocks ANR (Application Not Responding)
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            tvStatus.setText("Déblocage du Thread UI (Amani B2). Évitez Thread.sleep sur le Main Thread !");
        });

        // GOOD PRACTICE: Non-blocking asynchronous handling using Handler / postDelayed
        btnNonBlock.setOnClickListener(v -> {
            tvStatus.setText("Opération en arrière-plan (5s)... Le UI Thread reste fluide et réactif !");
            btnNonBlock.setEnabled(false);

            handler.postDelayed(() -> {
                tvStatus.setText("Opération terminée avec succès sans bloquer le UI Thread (Amani B2).");
                btnNonBlock.setEnabled(true);
            }, 5000);
        });
    }
}
