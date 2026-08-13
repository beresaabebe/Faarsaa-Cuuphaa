package com.beckytech.faarsaacuuphaa.activity;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.beckytech.faarsaacuuphaa.R;
import com.beckytech.faarsaacuuphaa.databinding.ActivitySettingsBinding;
import com.beckytech.faarsaacuuphaa.utils.AdManager;
import com.beckytech.faarsaacuuphaa.utils.ThemeManager;

public class SettingsActivity extends AppCompatActivity {

    private ActivitySettingsBinding binding;
    private final Handler handler = new Handler(Looper.getMainLooper());
    private Runnable adsCheckRunnable;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        EdgeToEdge.enable(this);
        super.onCreate(savedInstanceState);
        binding = ActivitySettingsBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        ViewCompat.setOnApplyWindowInsetsListener(binding.appBarLayout, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(0, systemBars.top, 0, 0);
            return insets;
        });

        setSupportActionBar(binding.toolbar);
        binding.toolbar.setNavigationOnClickListener(v -> getOnBackPressedDispatcher().onBackPressed());

        setupThemeSelection();
        setupAdsToggle();
    }

    private void setupThemeSelection() {
        int currentTheme = ThemeManager.getInstance(this).getSelectedTheme();
        if (currentTheme == ThemeManager.THEME_LIGHT) {
            binding.themeToggleGroup.check(R.id.btnLightTheme);
        } else if (currentTheme == ThemeManager.THEME_DARK) {
            binding.themeToggleGroup.check(R.id.btnDarkTheme);
        } else {
            binding.themeToggleGroup.check(R.id.btnSystemTheme);
        }

        binding.themeToggleGroup.addOnButtonCheckedListener((group, checkedId, isChecked) -> {
            if (isChecked) {
                if (checkedId == R.id.btnLightTheme) {
                    ThemeManager.getInstance(this).setSelectedTheme(ThemeManager.THEME_LIGHT);
                } else if (checkedId == R.id.btnDarkTheme) {
                    ThemeManager.getInstance(this).setSelectedTheme(ThemeManager.THEME_DARK);
                } else if (checkedId == R.id.btnSystemTheme) {
                    ThemeManager.getInstance(this).setSelectedTheme(ThemeManager.THEME_SYSTEM);
                }
            }
        });
    }

    private void setupAdsToggle() {
        updateAdsStatus();
        
        binding.adsSwitch.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (!isChecked) {
                AdManager.getInstance(this).setAdsOffForTenMinutes();
                Toast("Ads disabled for 10 minutes");
            } else {
                AdManager.getInstance(this).setAdsOn();
                Toast("Ads enabled");
            }
            updateAdsStatus();
        });

        adsCheckRunnable = new Runnable() {
            @Override
            public void run() {
                updateAdsStatus();
                handler.postDelayed(this, 10000); // Check every 10 seconds
            }
        };
        handler.postDelayed(adsCheckRunnable, 10000);
    }

    private void updateAdsStatus() {
        boolean enabled = AdManager.getInstance(this).areAdsEnabled();
        binding.adsSwitch.setChecked(enabled);
        if (enabled) {
            binding.adsStatusTv.setText("Ads are currently enabled");
        } else {
            binding.adsStatusTv.setText("Ads are disabled until 10 minutes from now");
        }
    }

    private void Toast(String message) {
        android.widget.Toast.makeText(this, message, android.widget.Toast.LENGTH_SHORT).show();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (adsCheckRunnable != null) {
            handler.removeCallbacks(adsCheckRunnable);
        }
    }
}