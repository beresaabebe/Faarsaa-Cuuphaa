package com.beckytech.faarsaacuuphaa.activity;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.viewpager2.widget.ViewPager2;

import com.beckytech.faarsaacuuphaa.adapter.DetailPagerAdapter;
import com.beckytech.faarsaacuuphaa.contents.cuuphaa.SubTitleContents;
import com.beckytech.faarsaacuuphaa.contents.cuuphaa.TitleContents;
import com.beckytech.faarsaacuuphaa.databinding.ActivitySongDetailBinding;
import com.beckytech.faarsaacuuphaa.model.Model;
import com.beckytech.faarsaacuuphaa.utils.AdManager;

import java.util.ArrayList;
import java.util.List;

public class CuuphaaDetailActivity extends AppCompatActivity {
    private final TitleContents titleContents = new TitleContents();
    private final SubTitleContents subTitleContents = new SubTitleContents();
    private ActivitySongDetailBinding binding;
    private List<Model> modelList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        EdgeToEdge.enable(this);
        super.onCreate(savedInstanceState);
        binding = ActivitySongDetailBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        ViewCompat.setOnApplyWindowInsetsListener(binding.rootLayout, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            
            // Padding for AppBar
            binding.appBarLayout.setPadding(0, systemBars.top, 0, 0);
            
            // Calculate total bottom height (BottomAppBar + System Navigation Bar)
            // We'll apply this as bottom padding to our content layout
            binding.bottomAppBar.post(() -> {
                int bottomBarHeight = binding.bottomAppBar.getHeight();
                binding.contentLayout.setPadding(0, 0, 0, bottomBarHeight + systemBars.bottom);
            });
            
            // Bottom padding for the bar itself to respect nav bar
            binding.bottomAppBar.setPadding(0, 0, 0, systemBars.bottom);

            return insets;
        });

        setSupportActionBar(binding.toolbar);
        binding.toolbar.setNavigationOnClickListener(v -> getOnBackPressedDispatcher().onBackPressed());

        initData();

        DetailPagerAdapter adapter = new DetailPagerAdapter(modelList, model -> {
            startActivity(new Intent(this, TranslationActivity.class).putExtra("data", model.getSubTitle()));
        });
        binding.viewPager.setAdapter(adapter);

        Model initialModel = (Model) getIntent().getSerializableExtra("data");
        if (initialModel != null) {
            int index = getIndex(initialModel.getTitle());
            binding.viewPager.setCurrentItem(index, false);
            updateTitle(index);
        }

        binding.viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                updateTitle(position);
                AdManager.getInstance(CuuphaaDetailActivity.this).loadBannerAd(CuuphaaDetailActivity.this, binding.bannerContainer);
            }
        });

        binding.prevButton.setOnClickListener(v -> {
            int current = binding.viewPager.getCurrentItem();
            if (current > 0) {
                AdManager.getInstance(this).showInterstitialAd(this);
                binding.viewPager.setCurrentItem(current - 1);
            }
        });

        binding.nextButton.setOnClickListener(v -> {
            int current = binding.viewPager.getCurrentItem();
            if (current < modelList.size() - 1) {
                AdManager.getInstance(this).showInterstitialAd(this);
                binding.viewPager.setCurrentItem(current + 1);
            }
        });

        binding.shareButton.setOnClickListener(v -> shareContents());
        binding.copyButton.setOnClickListener(v -> copyContents());

        AdManager.getInstance(this).loadBannerAd(this, binding.bannerContainer);
    }

    private void initData() {
        modelList = new ArrayList<>();
        for (int i = 0; i < titleContents.title.length; i++) {
            modelList.add(new Model(titleContents.title[i], subTitleContents.subTitle[i]));
        }
    }

    private void updateTitle(int position) {
        binding.collapsingToolbar.setTitle(modelList.get(position).getTitle());
    }

    private int getIndex(String title) {
        for (int i = 0; i < modelList.size(); i++) {
            if (modelList.get(i).getTitle().equals(title))
                return i;
        }
        return 0;
    }

    private void copyContents() {
        int index = binding.viewPager.getCurrentItem();
        ClipboardManager clipboardManager = (ClipboardManager) getSystemService(CLIPBOARD_SERVICE);
        ClipData clipData = ClipData.newPlainText(modelList.get(index).getTitle(), modelList.get(index).getSubTitle());
        clipboardManager.setPrimaryClip(clipData);
        Toast.makeText(this, "Song lyrics copied successfully!", Toast.LENGTH_SHORT).show();
    }

    private void shareContents() {
        int index = binding.viewPager.getCurrentItem();
        Intent shareContent = new Intent(Intent.ACTION_SEND);
        shareContent.setType("text/plain");
        shareContent.putExtra(Intent.EXTRA_SUBJECT, modelList.get(index).getTitle());
        shareContent.putExtra(Intent.EXTRA_TEXT, modelList.get(index).getSubTitle());
        startActivity(Intent.createChooser(shareContent, "Choose ways to share"));
    }
}