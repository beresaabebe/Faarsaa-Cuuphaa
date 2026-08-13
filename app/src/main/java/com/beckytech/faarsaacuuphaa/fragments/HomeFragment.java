package com.beckytech.faarsaacuuphaa.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.SearchView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.beckytech.faarsaacuuphaa.R;
import com.beckytech.faarsaacuuphaa.activity.CuuphaaDetailActivity;
import com.beckytech.faarsaacuuphaa.adapter.MainAdapter;
import com.beckytech.faarsaacuuphaa.contents.cuuphaa.SubTitleContents;
import com.beckytech.faarsaacuuphaa.contents.cuuphaa.TitleContents;
import com.beckytech.faarsaacuuphaa.model.Model;
import com.beckytech.faarsaacuuphaa.utils.AdManager;

import java.util.ArrayList;
import java.util.List;

public class HomeFragment extends Fragment implements MainAdapter.onSongClicked {

    private final TitleContents titleContents = new TitleContents();
    private final SubTitleContents subTitleContents = new SubTitleContents();
    private List<Model> list;
    private MainAdapter adapter;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_home, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        dataInitialize();
        RecyclerView recyclerView = view.findViewById(R.id.recycler_home);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setHasFixedSize(true);

        list.sort(MainAdapter.sort);
        adapter = new MainAdapter(list, this);
        recyclerView.setAdapter(adapter);

        SearchView searchView = view.findViewById(R.id.searchView);
        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                adapter.filter(query);
                return true;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                adapter.filter(newText);
                return true;
            }
        });

        AdManager.getInstance(getContext()).loadBannerAd(getActivity(), view.findViewById(R.id.banner_container));
    }

    private void dataInitialize() {
        list = new ArrayList<>();
        for (int i = 0; i < titleContents.title.length; i++) {
            list.add(new Model(titleContents.title[i], subTitleContents.subTitle[i]));
        }
    }

    @Override
    public void clickedSong(Model model) {
        AdManager.getInstance(getContext()).showInterstitialAd(getActivity());
        startActivity(new Intent(getContext(), CuuphaaDetailActivity.class).putExtra("data", model));
    }
}
