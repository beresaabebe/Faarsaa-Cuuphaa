package com.beckytech.faarsaacuuphaa.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.beckytech.faarsaacuuphaa.R;
import com.beckytech.faarsaacuuphaa.model.MoreModel;

import java.util.List;

public class MoreAdapter extends RecyclerView.Adapter<MoreAdapter.MoreViewHolder> {
    private final List<MoreModel> modelList;
    private final onMoreClicked moreClicked;

    public MoreAdapter(List<MoreModel> modelList, onMoreClicked moreClicked) {
        this.modelList = modelList;
        this.moreClicked = moreClicked;
    }

    @NonNull
    @Override
    public MoreViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new MoreViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.more_list_items, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull MoreViewHolder holder, int position) {
        MoreModel model = modelList.get(position);
        holder.title.setText(model.getTitle());
        holder.imageView.setImageResource(model.getImages());
        holder.itemView.setOnClickListener(v -> moreClicked.moreClicked(model));
    }

    @Override
    public int getItemCount() {
        return modelList.size();
    }

    public interface onMoreClicked {
        void moreClicked(MoreModel model);
    }

    public static class MoreViewHolder extends RecyclerView.ViewHolder {
        ImageView imageView;
        TextView title;

        public MoreViewHolder(@NonNull View itemView) {
            super(itemView);
            title = itemView.findViewById(R.id.name_title);
            imageView = itemView.findViewById(R.id.images);
        }
    }
}
