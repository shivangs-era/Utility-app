package com.example.utilityapp;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Locale;

public class StopwatchActivity extends AppCompatActivity {
    private TextView tvTime;
    private long seconds = 0;
    private boolean running = false;
    private Handler handler = new Handler(Looper.getMainLooper());

    private Runnable runnable = new Runnable() {
        @Override
        public void run() {
            if (running) {
                seconds++;
            }
            int hours = (int) (seconds / 3600);
            int minutes = (int) ((seconds % 3600) / 60);
            int secs = (int) (seconds % 60);
            String time = String.format(Locale.getDefault(), "%02d:%02d:%02d", hours, minutes, secs);
            tvTime.setText(time);
            handler.postDelayed(this, 1000);
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_stopwatch);

        tvTime = findViewById(R.id.tvTime);
        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        findViewById(R.id.btnStart).setOnClickListener(v -> running = true);
        findViewById(R.id.btnPause).setOnClickListener(v -> running = false);
        findViewById(R.id.btnReset).setOnClickListener(v -> {
            running = false;
            seconds = 0;
            tvTime.setText("00:00:00");
        });

        handler.post(runnable);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        handler.removeCallbacks(runnable);
    }
}
