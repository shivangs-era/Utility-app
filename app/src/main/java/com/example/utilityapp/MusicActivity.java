package com.example.utilityapp;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class MusicActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_music);

        // Back button to return to Dashboard
        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        // Play button
        findViewById(R.id.btnPlay).setOnClickListener(v -> {
            Intent intent = new Intent(MusicActivity.this, MusicService.class);
            intent.setAction("PLAY");
            startService(intent);
        });

        // Pause button
        findViewById(R.id.btnPause).setOnClickListener(v -> {
            Intent intent = new Intent(MusicActivity.this, MusicService.class);
            intent.setAction("PAUSE");
            startService(intent);
        });

        // Stop button
        findViewById(R.id.btnStop).setOnClickListener(v -> {
            Intent intent = new Intent(MusicActivity.this, MusicService.class);
            intent.setAction("STOP");
            startService(intent);
        });
    }
}
