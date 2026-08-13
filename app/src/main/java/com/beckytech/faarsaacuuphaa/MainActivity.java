package com.beckytech.faarsaacuuphaa;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;

import com.beckytech.faarsaacuuphaa.databinding.ActivityMainBinding;
import com.beckytech.faarsaacuuphaa.utils.ThemeManager;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        ThemeManager.getInstance(this).applyTheme();
        EdgeToEdge.enable(this);
        super.onCreate(savedInstanceState);
        ActivityMainBinding binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setSupportActionBar(binding.toolbar);

        ViewCompat.setOnApplyWindowInsetsListener(binding.main, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            // Apply only top and bottom insets to the root view to handle system bars
            // ConstraintLayout will handle the positioning of child views
            v.setPadding(systemBars.left, 0, systemBars.right, 0);
            
            // Apply top inset to AppBarLayout so it doesn't go under status bar
            binding.appBarLayout.setPadding(0, systemBars.top, 0, 0);
            
            // Apply bottom inset to BottomNavigationView so it doesn't go under nav bar
            binding.bottomNavigationView.setPadding(0, 0, 0, systemBars.bottom);

            return insets;
        });

        NavHostFragment navHostFragment = (NavHostFragment) getSupportFragmentManager()
                .findFragmentById(R.id.nav_host_fragment);
        if (navHostFragment != null) {
            NavController navController = navHostFragment.getNavController();
            
            AppBarConfiguration appBarConfiguration = new AppBarConfiguration.Builder(
                    R.id.home, R.id.others, R.id.more)
                    .build();
            
            NavigationUI.setupWithNavController(binding.toolbar, navController, appBarConfiguration);
            NavigationUI.setupWithNavController(binding.bottomNavigationView, navController);
        }
    }
}