package com.example.pgmanagementapp.ui.directory;

import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.pgmanagementapp.databinding.ItemDirectoryBinding;
import com.example.pgmanagementapp.models.User;

public class DirectoryAdapter extends ListAdapter<User, DirectoryAdapter.ViewHolder> {

    public DirectoryAdapter() {
        super(new DiffUtil.ItemCallback<User>() {
            @Override
            public boolean areItemsTheSame(@NonNull User oldItem, @NonNull User newItem) {
                return oldItem.getId().equals(newItem.getId());
            }

            @Override
            public boolean areContentsTheSame(@NonNull User oldItem, @NonNull User newItem) {
                return oldItem.equals(newItem);
            }
        });
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemDirectoryBinding binding = ItemDirectoryBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
        return new ViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        holder.bind(getItem(position));
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        private final ItemDirectoryBinding binding;

        ViewHolder(ItemDirectoryBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        void bind(User user) {
            binding.textName.setText(user.getName());
            binding.textRole.setText(user.getRole() + (user.getRoomNumber() != null ? " • Room " + user.getRoomNumber() : ""));
            
            String details = "";
            if (user.getFloor() != null) details += "Floor " + user.getFloor();
            if (user.getLanguage() != null) details += (details.isEmpty() ? "" : " • ") + user.getLanguage();
            if (user.getNativePlace() != null) details += (details.isEmpty() ? "" : " • ") + user.getNativePlace();
            binding.textDetails.setText(details);

            // Load avatar
            if (user.getProfileImageUrl() != null && !user.getProfileImageUrl().isEmpty()) {
                Glide.with(itemView.getContext())
                        .load(user.getProfileImageUrl())
                        .circleCrop()
                        .into(binding.imageViewAvatar);
            }

            // Call button
            binding.btnCall.setOnClickListener(v -> {
                Intent intent = new Intent(Intent.ACTION_DIAL);
                intent.setData(Uri.parse("tel:" + user.getPhone()));
                itemView.getContext().startActivity(intent);
            });
        }
    }
}

