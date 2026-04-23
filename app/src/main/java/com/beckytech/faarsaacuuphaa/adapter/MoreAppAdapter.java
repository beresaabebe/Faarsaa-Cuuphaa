package com.beckytech.faarsaacuuphaa.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.beckytech.faarsaacuuphaa.R;
import com.beckytech.faarsaacuuphaa.activity.MoreAppActivity;
import com.beckytech.faarsaacuuphaa.model.MoreAppsModel;
import com.google.android.gms.ads.AdView;

import java.util.List;

public class MoreAppAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder>  {
    private final List<Object> moreAppsModelList;
    private final onAppClicked appClicked;
    private final int ITEM_TYPE_CONTENT = 0;

    private final int ITEM_TYPE_BANNER = 1;
    public MoreAppAdapter(List<Object> moreAppsModeList, onAppClicked appClicked) {
        this.moreAppsModelList = moreAppsModeList;
        this.appClicked = appClicked;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        switch (viewType) {
            case ITEM_TYPE_CONTENT: return new AppViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.more_list_items, parent, false));
            case ITEM_TYPE_BANNER: default: return new AdviewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.ad_banner_fb, parent, false));
        }
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        int viewType = getItemViewType(position);
        switch (viewType) {
            case ITEM_TYPE_CONTENT:
                AppViewHolder appViewHolder = (AppViewHolder) holder;
                MoreAppsModel model = (MoreAppsModel) moreAppsModelList.get(position);
                appViewHolder.appName.setText(model.getAppName());
                appViewHolder.imageView.setImageResource(model.getImage());
                appViewHolder.itemView.setOnClickListener(v -> appClicked.appClicked(model));
                break;
            case ITEM_TYPE_BANNER: default:
                if (moreAppsModelList.get(position) instanceof AdView) {
                    AdviewHolder adviewHolder = (AdviewHolder) holder;
                    AdView adView = (AdView) moreAppsModelList.get(position);
                    ViewGroup viewGroup = (ViewGroup) adviewHolder.itemView;
                    if (viewGroup.getChildCount() > 0) viewGroup.removeAllViews();
                    if (adView.getParent() != null)
                        ((ViewGroup) adView.getParent()).removeView(adView);
                    viewGroup.addView(adView);
                }
        }
    }

    @Override
    public int getItemViewType(int position) {
        if (position == 0 || moreAppsModelList.get(position) != null) return ITEM_TYPE_CONTENT;
        else return (position % MoreAppActivity.ADS_PER_ITEM == 0) ? ITEM_TYPE_BANNER : ITEM_TYPE_CONTENT;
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

    public static class AdviewHolder extends RecyclerView.ViewHolder {
        public AdviewHolder(@NonNull View itemView) {
            super(itemView);
        }
    }
}
