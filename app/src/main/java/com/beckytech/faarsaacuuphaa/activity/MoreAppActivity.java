package com.beckytech.faarsaacuuphaa.activity;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.beckytech.faarsaacuuphaa.adapter.MoreAppAdapter;
import com.beckytech.faarsaacuuphaa.contents.moreapps.AppImages;
import com.beckytech.faarsaacuuphaa.contents.moreapps.AppNameTitle;
import com.beckytech.faarsaacuuphaa.contents.moreapps.AppUrl;
import com.beckytech.faarsaacuuphaa.databinding.ActivityMoreAppBinding;
import com.beckytech.faarsaacuuphaa.model.MoreAppsModel;
import com.beckytech.faarsaacuuphaa.utils.AdManager;

import java.util.ArrayList;
import java.util.List;

public class MoreAppActivity extends AppCompatActivity implements MoreAppAdapter.onAppClicked {
    private ActivityMoreAppBinding binding;
    private List<Object> modelList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        EdgeToEdge.enable(this);
        super.onCreate(savedInstanceState);
        binding = ActivityMoreAppBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        ViewCompat.setOnApplyWindowInsetsListener(binding.appBarLayout, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(0, systemBars.top, 0, 0);
            return insets;
        });

        setSupportActionBar(binding.toolbar);
        binding.toolbar.setNavigationOnClickListener(v -> getOnBackPressedDispatcher().onBackPressed());

        getData();
        MoreAppAdapter adapter = new MoreAppAdapter(modelList, this);
        binding.recyclerMore.setAdapter(adapter);

        AdManager.getInstance(this).loadBannerAd(this, binding.bannerContainer);
    }

    private void getData() {
        modelList = new ArrayList<>();
        for (int i = 0; i < AppNameTitle.appName.length; i++) {
            modelList.add(new MoreAppsModel(AppNameTitle.appName[i], AppUrl.url[i], AppImages.images[i]));
        }
    }

    @Override
    public void appClicked(MoreAppsModel model) {
        Intent intent = new Intent(Intent.ACTION_VIEW);
        String url = model.getUrl();
        String mainUrl = "https://play.google.com/store/apps/details?id=";
        if (!model.getAppName().equals("Get more apps from play store"))
            intent.setData(Uri.parse(mainUrl + url));
        else
            intent.setData(Uri.parse(url));
        startActivity(intent);
    }
}