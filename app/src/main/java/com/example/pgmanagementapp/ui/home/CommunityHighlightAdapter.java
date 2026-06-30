package com.example.pgmanagementapp.ui.home;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.pgmanagementapp.R;
import com.example.pgmanagementapp.models.CommunityPost;
import com.google.android.material.chip.Chip;

import java.text.SimpleDateFormat;
import java.util.Locale;

public class CommunityHighlightAdapter extends ListAdapter<CommunityPost, CommunityHighlightAdapter.ViewHolder> {

    public CommunityHighlightAdapter() {
        super(new DiffUtil.ItemCallback<CommunityPost>() {
            @Override
            public boolean areItemsTheSame(@NonNull CommunityPost oldItem, @NonNull CommunityPost newItem) {
                return oldItem.getId().equals(newItem.getId());
            }

            @Override
            public boolean areContentsTheSame(@NonNull CommunityPost oldItem, @NonNull CommunityPost newItem) {
                return oldItem.equals(newItem);
            }
        });
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_community_highlight, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        CommunityPost post = getItem(position);
        holder.bind(post);
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        private final ImageView imageViewPost;
        private final TextView textPostTitle;
        private final TextView textPostDescription;
        private final Chip chipCategory;

        ViewHolder(View view) {
            super(view);
            imageViewPost = view.findViewById(R.id.imageViewPost);
            textPostTitle = view.findViewById(R.id.textPostTitle);
            textPostDescription = view.findViewById(R.id.textPostDescription);
            chipCategory = view.findViewById(R.id.chipCategory);
        }

        void bind(CommunityPost post) {
            textPostTitle.setText(post.getTitle());
            textPostDescription.setText(post.getDescription());
            chipCategory.setText(post.getCategory());

            if (post.getImageUrl() != null && !post.getImageUrl().isEmpty()) {
                Glide.with(itemView.getContext())
                        .load(post.getImageUrl())
                        .placeholder(R.drawable.ic_menu_gallery)
                        .into(imageViewPost);
            }
        }
    }
}

