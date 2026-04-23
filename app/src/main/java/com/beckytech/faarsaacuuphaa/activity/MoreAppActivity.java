package com.beckytech.faarsaacuuphaa.activity;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.beckytech.faarsaacuuphaa.R;
import com.beckytech.faarsaacuuphaa.adapter.MoreAppAdapter;
import com.beckytech.faarsaacuuphaa.contents.moreapps.AppImages;
import com.beckytech.faarsaacuuphaa.contents.moreapps.AppNameTitle;
import com.beckytech.faarsaacuuphaa.contents.moreapps.AppUrl;
import com.beckytech.faarsaacuuphaa.databinding.ActivityMoreAppBinding;
import com.beckytech.faarsaacuuphaa.model.MoreAppsModel;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdView;

import java.util.ArrayList;
import java.util.List;

public class MoreAppActivity extends AppCompatActivity implements MoreAppAdapter.onAppClicked {
    ActivityMoreAppBinding binding;
    private List<Object> modelList;
    public static final int ADS_PER_ITEM = 4;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivityMoreAppBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        binding.cardView.setOnClickListener(v -> getOnBackPressedDispatcher().onBackPressed());

        binding.website.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_VIEW);
            intent.setData(Uri.parse("https://afanoromobatch.wordpress.com/"));
            startActivity(intent);
        });
        getData();
        MoreAppAdapter adapter = new MoreAppAdapter(modelList, this);
        binding.recyclerMore.setLayoutManager(new LinearLayoutManager(this));
        binding.recyclerMore.setAdapter(adapter);
        binding.recyclerMore.setHasFixedSize(true);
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