package com.beckytech.faarsaacuuphaa.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.beckytech.faarsaacuuphaa.R;
import com.beckytech.faarsaacuuphaa.model.Model;

import java.util.List;

public class DetailPagerAdapter extends RecyclerView.Adapter<DetailPagerAdapter.ViewHolder> {
    private final List<Model> modelList;
    private final OnDetailClickListener clickListener;

    public DetailPagerAdapter(List<Model> modelList, OnDetailClickListener clickListener) {
        this.modelList = modelList;
        this.clickListener = clickListener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_detail_page, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Model model = modelList.get(position);
        holder.songDetails.setText(model.getSubTitle());
        holder.songDetails.setOnClickListener(v -> clickListener.onDetailClick(model));
    }

    @Override
    public int getItemCount() {
        return modelList.size();
    }

    public interface OnDetailClickListener {
        void onDetailClick(Model model);
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView songDetails;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            songDetails = itemView.findViewById(R.id.songDetails);
        }
    }
}