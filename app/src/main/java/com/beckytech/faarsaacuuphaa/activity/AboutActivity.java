package com.beckytech.faarsaacuuphaa.activity;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.Spanned;
import android.text.method.LinkMovementMethod;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.text.HtmlCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.beckytech.faarsaacuuphaa.BuildConfig;
import com.beckytech.faarsaacuuphaa.adapter.AboutAdapter;
import com.beckytech.faarsaacuuphaa.contents.about.AboutImages;
import com.beckytech.faarsaacuuphaa.contents.about.AboutName;
import com.beckytech.faarsaacuuphaa.contents.about.AboutUrlContents;
import com.beckytech.faarsaacuuphaa.databinding.ActivityAboutBinding;
import com.beckytech.faarsaacuuphaa.model.AboutModel;
import com.beckytech.faarsaacuuphaa.utils.AdManager;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class AboutActivity extends AppCompatActivity implements AboutAdapter.OnLinkClicked {

    private ActivityAboutBinding binding;
    private List<AboutModel> list;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        EdgeToEdge.enable(this);
        super.onCreate(savedInstanceState);
        binding = ActivityAboutBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        ViewCompat.setOnApplyWindowInsetsListener(binding.appBarLayout, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(0, systemBars.top, 0, 0);
            return insets;
        });

        setSupportActionBar(binding.toolbar);
        binding.toolbar.setNavigationOnClickListener(v -> getOnBackPressedDispatcher().onBackPressed());

        String html = "<p style='text-align: justify;'>App'n kun <b>Faarsaa Cuuphaa</b> kan jedhuun kan qophaa'ee yeroo ta'u, Faarsaa cuuphaa wajjiin kan wal qabatee yoo xiqqaate <b>30</b> ol kan ta'uu of keessaa qaba. Kana malees appiin kun faarsaa yeroo ayyaanaa haala adda addaattifi bifa baay'ee namatti tolun kan faarfatamaan hundaa kan of keessaa qabuudha. App kana bilbila keessaan irratti fe'achuun waan gaariifi jabeeffamuu qabudha.</p>";
        String p2 = "<p style='text-align: justify;'>App kana malees, App Amantaa kan ta'an baay'ee hojjechuun <a href='https://play.google.com/store/apps/dev?id=6669279757479011928&hl=en'><b>Play store</b></a> irraa waan qabnuuf itti fayyadamaan asumaan dhamsa keenya.</p>";
        String p3 = "<p style='text-align: justify;'>Walaloo faarfannoota kana kan qopheessan faarfattoota obboloota lamaan <a href='https://web.facebook.com/kooeel'>F/taa Koo’eel Shawaa</a> fi F/taa Daawwit Asaffaa yeroo ta'u, Walaloo faarfannoota kana irratti yaadas ta'ee gaaffii yoo qabdu ta'ee kalatiin F/taa Koo’eel Shawaa lakkoofsa bilbilaa <a href='tel:0912203344'>0912203344</a> akkasumas F/taa Daawwit Asaffaa <a href='tel:093095722'>0930957228</a> bilbiluun gaafachuu ni dandeessu.</p>";
        String p4 = "<p style=\"text-align: justify;\">App kana irratti yaada adda ta'e qabdu taanan, kanneen armaan gadii fayyadamuun nu dubbisuu ni dandeessu. <i>Ayyaanni Waaqayyoo bakka jirtan hundatti isiniif haa baay'atu!</i></p>";

        Spanned spanned = HtmlCompat.fromHtml(html + p2 + p3 + p4, HtmlCompat.FROM_HTML_MODE_COMPACT);
        binding.webView.setText(spanned);
        binding.webView.setMovementMethod(LinkMovementMethod.getInstance());

        getData();
        AboutAdapter adapter = new AboutAdapter(list, this);
        binding.recyclerAbout.setAdapter(adapter);

        binding.versionTv.setText(String.format(Locale.ENGLISH, "Version %s", BuildConfig.VERSION_NAME));

        AdManager.getInstance(this).loadBannerAd(this, binding.bannerContainer);
    }

    private void getData() {
        list = new ArrayList<>();
        for (int i = 0; i < AboutName.name.length; i++) {
            list.add(new AboutModel(AboutImages.images[i], AboutName.name[i], AboutUrlContents.url[i]));
        }
    }

    @Override
    public void linkClicked(AboutModel model) {
        Intent intent = new Intent(Intent.ACTION_VIEW);
        intent.setData(Uri.parse(model.getUrl()));
        startActivity(intent);
    }
}