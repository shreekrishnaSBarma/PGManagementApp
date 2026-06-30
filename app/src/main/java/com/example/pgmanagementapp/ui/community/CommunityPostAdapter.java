package com.example.pgmanagementapp.ui.community;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.pgmanagementapp.R;
import com.example.pgmanagementapp.databinding.ItemCommunityPostBinding;
import com.example.pgmanagementapp.models.CommunityPost;
import com.google.android.material.chip.Chip;

import java.text.SimpleDateFormat;
import java.util.Locale;

public class CommunityPostAdapter extends ListAdapter<CommunityPost, CommunityPostAdapter.ViewHolder> {

    public CommunityPostAdapter() {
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
        ItemCommunityPostBinding binding = ItemCommunityPostBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
        return new ViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        holder.bind(getItem(position));
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        private final ItemCommunityPostBinding binding;

        ViewHolder(ItemCommunityPostBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        void bind(CommunityPost post) {
            binding.textUserName.setText(post.getUserName());
            binding.textTitle.setText(post.getTitle());
            binding.textDescription.setText(post.getDescription());
            binding.chipCategory.setText(post.getCategory());
            binding.textCommentCount.setText("💬 " + post.getCommentCount());

            // Format timestamp
            SimpleDateFormat sdf = new SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.getDefault());
            binding.textTimestamp.setText(sdf.format(post.getTimestamp()));

            // Set resolved status
            Chip chipResolved = binding.chipResolved;
            if (post.isResolved()) {
                chipResolved.setChipBackgroundColorResource(R.color.secondary);
                chipResolved.setText("Resolved");
            } else {
                chipResolved.setChipBackgroundColorResource(R.color.neutral);
                chipResolved.setText("Open");
            }

            // Load image if available
            if (post.getImageUrl() != null && !post.getImageUrl().isEmpty()) {
                binding.imageViewPost.setVisibility(View.VISIBLE);
                Glide.with(itemView.getContext())
                        .load(post.getImageUrl())
                        .into(binding.imageViewPost);
            } else {
                binding.imageViewPost.setVisibility(View.GONE);
            }

            // Load avatar
            if (post.getUserAvatarUrl() != null && !post.getUserAvatarUrl().isEmpty()) {
                Glide.with(itemView.getContext())
                        .load(post.getUserAvatarUrl())
                        .circleCrop()
                        .into(binding.imageViewAvatar);
            }
        }
    }
}

