package com.example.utilityapp;

import android.Manifest;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraManager;
import android.os.Bundle;
import android.provider.Settings;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

public class MainActivity extends AppCompatActivity {
    private boolean isTorchOn = false;
    private CameraManager cameraManager;
    private String cameraId;
    private AppDatabase db;
    private static final int CAMERA_PERMISSION_CODE = 101;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        db = AppDatabase.getInstance(this);

        // Torch setup
        cameraManager = (CameraManager) getSystemService(Context.CAMERA_SERVICE);
        try {
            if (cameraManager != null && cameraManager.getCameraIdList().length > 0) {
                cameraId = cameraManager.getCameraIdList()[0];
            }
        } catch (CameraAccessException e) {
            e.printStackTrace();
        }

        // --- Core Utilities ---
        
        // Torch Toggle
        findViewById(R.id.cardTorch).setOnClickListener(v -> {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED) {
                toggleTorch();
            } else {
                ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.CAMERA}, CAMERA_PERMISSION_CODE);
            }
        });

        // Wi-Fi Settings
        findViewById(R.id.cardWifi).setOnClickListener(v -> {
            startActivity(new Intent(Settings.ACTION_WIFI_SETTINGS));
        });

        // Bluetooth Settings
        findViewById(R.id.cardBluetooth).setOnClickListener(v -> {
            startActivity(new Intent(Settings.ACTION_BLUETOOTH_SETTINGS));
        });

        // --- Navigation ---

        findViewById(R.id.cardCalculator).setOnClickListener(v -> {
            startActivity(new Intent(this, CalculatorActivity.class));
        });

        findViewById(R.id.cardMusic).setOnClickListener(v -> {
            startActivity(new Intent(this, MusicActivity.class));
        });

        findViewById(R.id.cardGame).setOnClickListener(v -> {
            startActivity(new Intent(this, TicTacToeActivity.class));
        });

        // --- New Features (Expansion) ---

        findViewById(R.id.btnCamera).setOnClickListener(v -> {
            startActivity(new Intent(this, CameraActivity.class));
        });

        findViewById(R.id.btnHardware).setOnClickListener(v -> {
            startActivity(new Intent(this, HardwareActivity.class));
        });

        findViewById(R.id.btnOcr).setOnClickListener(v -> {
            startActivity(new Intent(this, OcrActivity.class));
        });

        findViewById(R.id.btnHabits).setOnClickListener(v -> {
            startActivity(new Intent(this, HabitActivity.class));
        });

        findViewById(R.id.btnStopwatch).setOnClickListener(v -> {
            startActivity(new Intent(this, StopwatchActivity.class));
        });

        // Logout
        findViewById(R.id.cardLogout).setOnClickListener(v -> logout());
    }

    private void toggleTorch() {
        try {
            if (cameraId != null) {
                isTorchOn = !isTorchOn;
                cameraManager.setTorchMode(cameraId, isTorchOn);
                Toast.makeText(this, isTorchOn ? "Flashlight ON" : "Flashlight OFF", Toast.LENGTH_SHORT).show();
            }
        } catch (CameraAccessException e) {
            Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == CAMERA_PERMISSION_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                toggleTorch();
            } else {
                Toast.makeText(this, "Camera permission required for Torch", Toast.LENGTH_SHORT).show();
            }
        }
    }

    private void logout() {
        User user = db.userDao().getLoggedInUser();
        if (user != null) {
            user.isLoggedIn = false;
            db.userDao().update(user);
        }
        startActivity(new Intent(this, LoginActivity.class));
        finish();
    }
}
