package com.beckytech.faarsaacuuphaa;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.beckytech.faarsaacuuphaa.databinding.ActivityMainBinding;
import com.beckytech.faarsaacuuphaa.fragments.HomeFragment;
import com.beckytech.faarsaacuuphaa.fragments.MoreFragment;
import com.beckytech.faarsaacuuphaa.fragments.OthersFragment;

public class MainActivity extends AppCompatActivity {

    ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        replaceFragment(new HomeFragment());
        binding.bottomNavigationView.setBackground(null);
        binding.bottomNavigationView.setOnItemSelectedListener(item -> {
            if (item.getItemId() == R.id.home)
                replaceFragment(new HomeFragment());
            if (item.getItemId() == R.id.more)
                replaceFragment(new MoreFragment());
            if (item.getItemId() == R.id.others)
                replaceFragment(new OthersFragment());
            return true;
        });
    }

    private void replaceFragment(Fragment fragment) {
        FragmentManager manager = getSupportFragmentManager();
        FragmentTransaction fragmentTransaction = manager.beginTransaction();
        fragmentTransaction.replace(R.id.frame_layout, fragment);
        fragmentTransaction.commit();
    }
}