package com.beckytech.faarsaacuuphaa.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.beckytech.faarsaacuuphaa.R;
import com.beckytech.faarsaacuuphaa.activity.OtherDetailActivity;
import com.beckytech.faarsaacuuphaa.adapter.MainAdapter;
import com.beckytech.faarsaacuuphaa.contents.others.OthersSubTitle;
import com.beckytech.faarsaacuuphaa.contents.others.OthersTitle;
import com.beckytech.faarsaacuuphaa.model.Model;

import java.util.ArrayList;
import java.util.List;

public class OthersFragment extends Fragment implements MainAdapter.onSongClicked {

    private final OthersTitle othersTitle = new OthersTitle();
    private final OthersSubTitle othersSubTitle = new OthersSubTitle();
    private List<Model> list;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_others, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        RecyclerView recyclerView = view.findViewById(R.id.recycler_others);
        dataInitialize();
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setHasFixedSize(true);
        MainAdapter adapter = new MainAdapter(list, this);
        list.sort(MainAdapter.sort);
        recyclerView.setAdapter(adapter);

        if (list.isEmpty())
            Log.w("OthersFragment", "List is empty. Consider loading data.");
    }

    private void dataInitialize() {
        list = new ArrayList<>();
        for (int i = 0; i < othersTitle.title.length; i++) {
            list.add(new Model(othersTitle.title[i], othersSubTitle.subTitle[i]));
        }
    }

    @Override
    public void clickedSong(Model model) {
        requireActivity().startActivity(new Intent(getContext(), OtherDetailActivity.class).putExtra("data", model));
    }
}