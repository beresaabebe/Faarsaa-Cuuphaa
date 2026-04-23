package com.beckytech.faarsaacuuphaa.activity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.beckytech.faarsaacuuphaa.R;

public class TranslationActivity extends AppCompatActivity {
    private final String TAG = TranslationActivity.class.getSimpleName();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_translation);
        allContents();
    }

    private void allContents() {
        Intent intent = getIntent();
        String data = intent.getStringExtra("data");

        findViewById(R.id.back_translator).setOnClickListener(v -> getOnBackPressedDispatcher().onBackPressed());

        TextView title = findViewById(R.id.tv_title_translator);
        title.setText(data);

        WebView webView = findViewById(R.id.webView);
        webView.loadUrl("https://translate.google.com/?sl=om&tl=en&text=" + data + "&op=translate");
        webView.setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                return super.shouldOverrideUrlLoading(view, request);
            }

            @SuppressLint("SetTextI18n")
            @Override
            public void onPageStarted(WebView view, String url, Bitmap favicon) {
                super.onPageStarted(view, url, favicon);
                title.setText("Loading....");
            }

            @Override
            public void onPageFinished(WebView view, String url) {
                super.onPageFinished(view, url);
                title.setText(view.getTitle());
            }

            @Override
            public void onReceivedError(WebView view, WebResourceRequest request, WebResourceError error) {
                super.onReceivedError(view, request, error);
                Toast.makeText(TranslationActivity.this, "No internet connection!", Toast.LENGTH_SHORT).show();
            }
        });
    }
}