package com.beckytech.faarsaacuuphaa.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.beckytech.faarsaacuuphaa.R;
import com.beckytech.faarsaacuuphaa.model.Model;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class MainAdapter extends RecyclerView.Adapter<MainAdapter.SongViewHolder> {
    public static Comparator<Model> sort = Comparator.comparing(Model::getTitle);
    private final List<Model> modelList;
    private List<Model> filteredList;
    private final onSongClicked songClicked;

    public MainAdapter(List<Model> modelList, onSongClicked songClicked) {
        this.modelList = modelList;
        this.filteredList = new ArrayList<>(modelList);
        this.songClicked = songClicked;
    }

    @NonNull
    @Override
    public SongViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new SongViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.list_activity, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull SongViewHolder holder, int position) {
        Model model = filteredList.get(position);
        holder.title.setText(model.getTitle());
        holder.subTitle.setText(model.getSubTitle());

        holder.itemView.setOnClickListener(v -> songClicked.clickedSong(model));
    }

    @Override
    public int getItemCount() {
        return filteredList.size();
    }

    public void filter(String query) {
        if (query.isEmpty()) {
            filteredList = new ArrayList<>(modelList);
        } else {
            filteredList = modelList.stream()
                    .filter(model -> model.getTitle().toLowerCase().contains(query.toLowerCase()) 
                            || model.getSubTitle().toLowerCase().contains(query.toLowerCase()))
                    .collect(Collectors.toList());
        }
        notifyDataSetChanged();
    }

    public interface onSongClicked {
        void clickedSong(Model model);
    }

    protected static class SongViewHolder extends RecyclerView.ViewHolder {

        TextView title, subTitle;

        public SongViewHolder(@NonNull View itemView) {
            super(itemView);
            title = itemView.findViewById(R.id.song_title);
            subTitle = itemView.findViewById(R.id.song_sub_title);
        }
    }
}
