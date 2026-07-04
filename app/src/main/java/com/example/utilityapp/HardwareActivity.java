package com.example.utilityapp;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.BatteryManager;
import android.os.Bundle;
import android.os.Environment;
import android.os.StatFs;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.io.File;

public class HardwareActivity extends AppCompatActivity {
    private TextView tvBatteryPct, tvBatteryHealth, tvBatteryTemp;
    private TextView tvStorageTotal, tvStorageAvailable;

    private BroadcastReceiver batteryReceiver = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) {
            int level = intent.getIntExtra(BatteryManager.EXTRA_LEVEL, -1);
            int scale = intent.getIntExtra(BatteryManager.EXTRA_SCALE, -1);
            float pct = level * 100 / (float) scale;
            tvBatteryPct.setText("Percentage: " + (int)pct + "%");

            int health = intent.getIntExtra(BatteryManager.EXTRA_HEALTH, -1);
            String healthStr = getBatteryHealthString(health);
            tvBatteryHealth.setText("Health: " + healthStr);

            int temp = intent.getIntExtra(BatteryManager.EXTRA_TEMPERATURE, -1);
            tvBatteryTemp.setText("Temperature: " + (temp / 10.0) + "°C");
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hardware);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        tvBatteryPct = findViewById(R.id.tvBatteryPct);
        tvBatteryHealth = findViewById(R.id.tvBatteryHealth);
        tvBatteryTemp = findViewById(R.id.tvBatteryTemp);
        tvStorageTotal = findViewById(R.id.tvStorageTotal);
        tvStorageAvailable = findViewById(R.id.tvStorageAvailable);

        updateStorageInfo();
    }

    @Override
    protected void onResume() {
        super.onResume();
        registerReceiver(batteryReceiver, new IntentFilter(Intent.ACTION_BATTERY_CHANGED));
    }

    @Override
    protected void onPause() {
        super.onPause();
        unregisterReceiver(batteryReceiver);
    }

    private void updateStorageInfo() {
        File path = Environment.getDataDirectory();
        StatFs stat = new StatFs(path.getPath());
        long blockSize = stat.getBlockSizeLong();
        long totalBlocks = stat.getBlockCountLong();
        long availableBlocks = stat.getAvailableBlocksLong();

        double totalGB = (totalBlocks * blockSize) / (1024.0 * 1024.0 * 1024.0);
        double availableGB = (availableBlocks * blockSize) / (1024.0 * 1024.0 * 1024.0);

        tvStorageTotal.setText(String.format("Total: %.2f GB", totalGB));
        tvStorageAvailable.setText(String.format("Available: %.2f GB", availableGB));
    }

    private String getBatteryHealthString(int health) {
        switch (health) {
            case BatteryManager.BATTERY_HEALTH_COLD: return "Cold";
            case BatteryManager.BATTERY_HEALTH_DEAD: return "Dead";
            case BatteryManager.BATTERY_HEALTH_GOOD: return "Good";
            case BatteryManager.BATTERY_HEALTH_OVERHEAT: return "Overheat";
            case BatteryManager.BATTERY_HEALTH_OVER_VOLTAGE: return "Over Voltage";
            case BatteryManager.BATTERY_HEALTH_UNKNOWN: return "Unknown";
            case BatteryManager.BATTERY_HEALTH_UNSPECIFIED_FAILURE: return "Unspecified Failure";
            default: return "Unknown";
        }
    }
}
