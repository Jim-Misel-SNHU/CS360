package com.example.inventoryappjimmisel;

import android.Manifest;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.OnBackPressedCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private int currentScreen = R.layout.activity_main;
    private boolean permissionRequested = false;

    private final ActivityResultLauncher<String> smsPermissionLauncher =
            registerForActivityResult(new ActivityResultContracts.RequestPermission(), granted -> {
                permissionRequested = true;
                if (currentScreen == R.layout.activity_notifications) {
                    updateSmsStatus();
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
        if (savedInstanceState != null) {
            currentScreen = savedInstanceState.getInt("screen", R.layout.activity_main);
            permissionRequested = savedInstanceState.getBoolean("permissionRequested");
        }
        showScreen(currentScreen);
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                if (currentScreen == R.layout.activity_add_item ||
                        currentScreen == R.layout.activity_notifications) {
                    showScreen(R.layout.activity_inventory);
                } else if (currentScreen == R.layout.activity_inventory) {
                    showScreen(R.layout.activity_main);
                } else {
                    finish();
                }
            }
        });
    }

    // Display the selected UI layout and connect its navigation buttons.
    private void showScreen(int layout) {
        currentScreen = layout;
        setContentView(layout);
        View root = findViewById(R.id.main);
        ViewCompat.setOnApplyWindowInsetsListener(root, (v, insets) -> {
            Insets safe = insets.getInsets(WindowInsetsCompat.Type.systemBars()
                    | WindowInsetsCompat.Type.displayCutout() | WindowInsetsCompat.Type.ime());
            v.setPadding(safe.left, safe.top, safe.right, safe.bottom);
            return insets;
        });
        ViewCompat.requestApplyInsets(root);

        if (layout == R.layout.activity_main) {
            findViewById(R.id.login_button).setOnClickListener(v -> previewLogin());
            findViewById(R.id.create_account_button).setOnClickListener(v -> previewLogin());
        } else if (layout == R.layout.activity_inventory) {
            findViewById(R.id.add_item_button).setOnClickListener(v -> showScreen(R.layout.activity_add_item));
            findViewById(R.id.notifications_button).setOnClickListener(v -> showScreen(R.layout.activity_notifications));
            findViewById(R.id.logout_button).setOnClickListener(v -> showScreen(R.layout.activity_main));
            // These sample rows demonstrate the future database controls.
            int[] controls = {R.id.minus_1, R.id.plus_1, R.id.delete_1,
                    R.id.minus_2, R.id.plus_2, R.id.delete_2,
                    R.id.minus_3, R.id.plus_3, R.id.delete_3};
            for (int id : controls) {
                findViewById(id).setOnClickListener(v -> previewChange());
            }
        } else if (layout == R.layout.activity_add_item) {
            findViewById(R.id.save_item_button).setOnClickListener(v -> {
                previewChange();
                showScreen(R.layout.activity_inventory);
            });
            findViewById(R.id.cancel_item_button).setOnClickListener(v -> showScreen(R.layout.activity_inventory));
        } else if (layout == R.layout.activity_notifications) {
            findViewById(R.id.enable_sms_button).setOnClickListener(v -> requestSmsPermission());
            findViewById(R.id.skip_sms_button).setOnClickListener(v -> showScreen(R.layout.activity_inventory));
            findViewById(R.id.back_inventory_button).setOnClickListener(v -> showScreen(R.layout.activity_inventory));
            updateSmsStatus();
        }
    }

    private void previewLogin() {
        Toast.makeText(this, R.string.login_preview, Toast.LENGTH_SHORT).show();
        showScreen(R.layout.activity_inventory);
    }

    private void previewChange() {
        Toast.makeText(this, R.string.preview_only, Toast.LENGTH_SHORT).show();
    }

    // Project Three will check this again before sending any actual text.
    private boolean hasSmsPermission() {
        return ContextCompat.checkSelfPermission(this, Manifest.permission.SEND_SMS)
                == PackageManager.PERMISSION_GRANTED;
    }

    private void requestSmsPermission() {
        if (hasSmsPermission()) {
            updateSmsStatus();
        } else {
            smsPermissionLauncher.launch(Manifest.permission.SEND_SMS);
        }
    }

    private void updateSmsStatus() {
        TextView status = findViewById(R.id.sms_status);
        boolean granted = hasSmsPermission();
        if (granted) {
            status.setText(R.string.sms_enabled);
        } else if (permissionRequested) {
            status.setText(R.string.sms_denied);
        } else {
            status.setText(R.string.sms_disabled);
        }
        findViewById(R.id.enable_sms_button).setEnabled(!granted);
        // Do not send SMS in the UI-only project.
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (currentScreen == R.layout.activity_notifications) {
            updateSmsStatus();
        }
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        outState.putInt("screen", currentScreen);
        outState.putBoolean("permissionRequested", permissionRequested);
        super.onSaveInstanceState(outState);
    }
}
