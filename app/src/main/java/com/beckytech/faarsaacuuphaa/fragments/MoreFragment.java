package com.beckytech.faarsaacuuphaa.fragments;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;

import com.beckytech.faarsaacuuphaa.R;
import com.beckytech.faarsaacuuphaa.activity.AboutActivity;
import com.beckytech.faarsaacuuphaa.activity.MoreAppActivity;
import com.beckytech.faarsaacuuphaa.activity.SettingsActivity;
import com.beckytech.faarsaacuuphaa.adapter.MoreAdapter;
import com.beckytech.faarsaacuuphaa.contents.more.MoreImages;
import com.beckytech.faarsaacuuphaa.contents.more.MoreTitle;
import com.beckytech.faarsaacuuphaa.model.MoreModel;
import com.beckytech.faarsaacuuphaa.BuildConfig;
import com.beckytech.faarsaacuuphaa.utils.AdManager;

import java.util.ArrayList;
import java.util.List;

public class MoreFragment extends Fragment implements MoreAdapter.onMoreClicked {

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_more, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        RecyclerView recyclerView = view.findViewById(R.id.recycler_more);
        List<MoreModel> list = new ArrayList<>();
        for (int i = 0; i < MoreTitle.title.length; i++) {
            list.add(new MoreModel(MoreTitle.title[i], MoreImages.images[i]));
        }
        MoreAdapter adapter = new MoreAdapter(list, this);
        recyclerView.setAdapter(adapter);

        TextView versionTv = view.findViewById(R.id.versionTv);
        versionTv.setText(String.format("Version %s", BuildConfig.VERSION_NAME));

        AdManager.getInstance(getContext()).loadBannerAd(getActivity(), view.findViewById(R.id.banner_container));
    }

    @Override
    public void moreClicked(MoreModel model) {
        if (!model.getTitle().equals("Exit") && !model.getTitle().equals("Settings")) {
            AdManager.getInstance(getContext()).showInterstitialAd(getActivity());
        }
        switch (model.getTitle()) {
            case "More Apps":
                startActivity(new Intent(requireActivity(), MoreAppActivity.class));
                break;
            case "About us":
                startActivity(new Intent(requireActivity(), AboutActivity.class));
                break;
            case "Settings":
                startActivity(new Intent(requireActivity(), SettingsActivity.class));
                break;
            case "Privacy":
                privacyContents();
                break;
            case "Update":
            case "Rate":
                rateApps();
                break;
            case "Share":
                shareApps();
                break;
            case "Exit":
                exitButton();
                break;
        }
    }

    private void privacyContents() {
        String privacy = "https://yoosaad.com/privacy/";
        Intent intent = new Intent(Intent.ACTION_VIEW).setData(Uri.parse(privacy));
        startActivity(intent);
    }

    private void rateApps() {
        String url = "https://play.google.com/store/apps/details?id=" + requireActivity().getPackageName();
        Intent intent = new Intent(Intent.ACTION_VIEW).setData(Uri.parse(url));
        startActivity(intent);
    }

    private void shareApps() {
        String url = "https://play.google.com/store/apps/details?id=" + requireActivity().getPackageName();
        Toast.makeText(requireActivity(), "Share me, let other know about me!", Toast.LENGTH_SHORT).show();
        Intent intent = new Intent(Intent.ACTION_SEND);
        intent.setType("text/plain");
        intent.putExtra(Intent.EXTRA_SUBJECT, "I'm glad you're sharing me!");
        intent.putExtra(Intent.EXTRA_TEXT, "Download this app from play store. " + url);
        requireActivity().startActivity(Intent.createChooser(intent, "Share me via "));
    }

    private void exitButton() {
        new MaterialAlertDialogBuilder(requireActivity())
                .setTitle("Cufuu?")
                .setMessage("Cufuu barbaadduu?")
                .setCancelable(true)
                .setPositiveButton("Eeyyen", (dialog, which) -> requireActivity().finish())
                .setNegativeButton("Lakki", (dialog, which) -> Toast.makeText(getContext(), "Galata guddaa qabdu waan fayyadamtaniif!", Toast.LENGTH_SHORT).show())
                .show();
    }
}