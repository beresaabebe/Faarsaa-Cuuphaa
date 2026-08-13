package com.beckytech.faarsaacuuphaa.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.beckytech.faarsaacuuphaa.R;
import com.beckytech.faarsaacuuphaa.model.MoreAppsModel;

import java.util.List;

public class MoreAppAdapter extends RecyclerView.Adapter<MoreAppAdapter.AppViewHolder> {
    private final List<Object> moreAppsModelList;
    private final onAppClicked appClicked;

    public MoreAppAdapter(List<Object> moreAppsModelList, onAppClicked appClicked) {
        this.moreAppsModelList = moreAppsModelList;
        this.appClicked = appClicked;
    }

    @NonNull
    @Override
    public AppViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new AppViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.more_list_items, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull AppViewHolder holder, int position) {
        Object item = moreAppsModelList.get(position);
        if (item instanceof MoreAppsModel) {
            MoreAppsModel model = (MoreAppsModel) item;
            holder.appName.setText(model.getAppName());
            holder.imageView.setImageResource(model.getImage());
            holder.itemView.setOnClickListener(v -> appClicked.appClicked(model));
        }
    }

    @Override
    public int getItemCount() {
        return moreAppsModelList.size();
    }

    public interface onAppClicked {
        void appClicked(MoreAppsModel model);
    }

    public static class AppViewHolder extends RecyclerView.ViewHolder {
        private final TextView appName;
        private final ImageView imageView;

        public AppViewHolder(@NonNull View itemView) {
            super(itemView);
            appName = itemView.findViewById(R.id.name_title);
            imageView = itemView.findViewById(R.id.images);
        }
    }
}
