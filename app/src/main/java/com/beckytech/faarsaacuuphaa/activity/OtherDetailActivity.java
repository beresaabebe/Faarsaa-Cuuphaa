package com.beckytech.faarsaacuuphaa.activity;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.WindowMetrics;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.beckytech.faarsaacuuphaa.R;
import com.beckytech.faarsaacuuphaa.contents.others.OthersSubTitle;
import com.beckytech.faarsaacuuphaa.contents.others.OthersTitle;
import com.beckytech.faarsaacuuphaa.model.Model;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.MobileAds;

public class OtherDetailActivity extends AppCompatActivity implements View.OnClickListener {

    private final OthersTitle titleContents = new OthersTitle();
    private final OthersSubTitle subTitleContents = new OthersSubTitle();
    private TextView title, subtitle;
    private int currentIndex;
    private FrameLayout adContainerView;
    private Model model;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_song_detail);
        mainContents();
        loadBannerAd();
    }

    private void mainContents() {

        title = findViewById(R.id.song_title);
        title.setSelected(true);
        subtitle = findViewById(R.id.songDetails);

        ImageButton share = findViewById(R.id.shareButton);
        ImageButton copy = findViewById(R.id.copyButton);
        ImageButton prev = findViewById(R.id.prevButton);
        ImageButton next = findViewById(R.id.nextButton);
        ImageButton back_arrow = findViewById(R.id.back_arrow);
        adContainerView = findViewById(R.id.banner_container);

        share.setOnClickListener(this);
        copy.setOnClickListener(this);
        prev.setOnClickListener(this);
        next.setOnClickListener(this);
        back_arrow.setOnClickListener(v -> getOnBackPressedDispatcher().onBackPressed());

        Intent intent = getIntent();
        model = (Model) intent.getSerializableExtra("data");

        assert model != null;
        currentIndex = getIndex(model.getTitle());
        title.setText(model.getTitle());
        subtitle.setText(model.getSubTitle());
        subtitle.setOnClickListener(this);
    }

    private int getIndex(String title) {
        for (int i = 0; i < titleContents.title.length; i++) {
            if (titleContents.title[i].equals(title))
                return i;
        }
        return -1;
    }

    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.prevButton)
            previousContents();
        if (v.getId() == R.id.nextButton)
            nextContents();
        if (v.getId() == R.id.shareButton)
            shareContents(currentIndex);
        if (v.getId() == R.id.copyButton)
            copyContents(currentIndex);
        if (v.getId() == R.id.songDetails)
            startActivity(new Intent(this, TranslationActivity.class).putExtra("data", model.getSubTitle()));
    }

    private void copyContents(int currentIndex) {
        ClipboardManager clipboardManager = (ClipboardManager) getSystemService(CLIPBOARD_SERVICE);
        ClipData clipData = ClipData.newPlainText(titleContents.title[currentIndex], subTitleContents.subTitle[currentIndex]);
        clipboardManager.setPrimaryClip(clipData);
        Toast.makeText(this, "Song lyrics copied successfully!", Toast.LENGTH_SHORT).show();
    }

    private void shareContents(int currentIndex) {
        Intent shareContent = new Intent(Intent.ACTION_SEND);
        shareContent.setType("text/plain");
        shareContent.putExtra(Intent.EXTRA_SUBJECT, titleContents.title[currentIndex]);
        shareContent.putExtra(Intent.EXTRA_TEXT, subTitleContents.subTitle[currentIndex]);
        startActivity(Intent.createChooser(shareContent, "Choose ways to share"));
        loadBannerAd();
    }

    private void nextContents() {
        if (currentIndex < titleContents.title.length - 1 && currentIndex > 0)
            currentIndex = getIndex(titleContents.title[currentIndex + 1]);
        else if (currentIndex < titleContents.title.length - 1 || currentIndex >= 0)
            currentIndex = getIndex(titleContents.title[currentIndex + 1]);
        else
            currentIndex = getIndex(titleContents.title[titleContents.title.length - 1]);
        loadBannerAd();
        getContent(currentIndex);
    }

    private void previousContents() {
        if (currentIndex < titleContents.title.length && currentIndex > 0)
            currentIndex = getIndex(titleContents.title[currentIndex - 1]);
        else
            currentIndex = getIndex(titleContents.title[titleContents.title.length - 1]);
        loadBannerAd();
        getContent(currentIndex);
    }

    private void getContent(int currentIndex) {
        title.setText(titleContents.title[currentIndex]);
        subtitle.setText(subTitleContents.subTitle[currentIndex]);
    }

    // Get the ad size with screen width.
    public AdSize getAdSize() {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int adWidthPixels = displayMetrics.widthPixels;

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            WindowMetrics windowMetrics = this.getWindowManager().getCurrentWindowMetrics();
            adWidthPixels = windowMetrics.getBounds().width();
        }

        float density = displayMetrics.density;
        int adWidth = (int) (adWidthPixels / density);
        return AdSize.getCurrentOrientationAnchoredAdaptiveBannerAdSize(this, adWidth);
    }

    private void loadBannerAd() {
        new Thread(() -> MobileAds.initialize(this, initializationStatus -> {
        })).start();

        AdView adView = new AdView(this);
        adView.setAdUnitId(getString(R.string.ad_banner_ad_unit));
        adView.setAdSize(getAdSize());

        adContainerView.removeAllViews();
        adContainerView.addView(adView);

        AdRequest adRequest = new AdRequest.Builder().build();
        adView.loadAd(adRequest);
    }
}