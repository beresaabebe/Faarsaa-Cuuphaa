package com.beckytech.faarsaacuuphaa;

import android.app.Application;

import com.beckytech.faarsaacuuphaa.utils.AdManager;
import com.beckytech.faarsaacuuphaa.utils.AppOpenManager;
import com.beckytech.faarsaacuuphaa.utils.ThemeManager;

public class MyApplication extends Application {
    @Override
    public void onCreate() {
        super.onCreate();
        // Initialize managers
        ThemeManager.getInstance(this).applyTheme();
        AdManager.getInstance(this);
        new AppOpenManager(this);
    }
}