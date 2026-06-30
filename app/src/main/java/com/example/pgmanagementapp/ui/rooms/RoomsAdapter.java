package com.example.pgmanagementapp.ui.rooms;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;

import com.example.pgmanagementapp.R;
import com.example.pgmanagementapp.databinding.ItemRoomBinding;
import com.example.pgmanagementapp.models.Room;

public class RoomsAdapter extends ListAdapter<Room, RoomsAdapter.ViewHolder> {

    public RoomsAdapter() {
        super(new DiffUtil.ItemCallback<Room>() {
            @Override
            public boolean areItemsTheSame(@NonNull Room oldItem, @NonNull Room newItem) {
                return oldItem.getId().equals(newItem.getId());
            }

            @Override
            public boolean areContentsTheSame(@NonNull Room oldItem, @NonNull Room newItem) {
                return oldItem.equals(newItem);
            }
        });
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemRoomBinding binding = ItemRoomBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
        return new ViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        holder.bind(getItem(position));
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        private final ItemRoomBinding binding;

        ViewHolder(ItemRoomBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        void bind(Room room) {
            binding.textRoomNumber.setText("Room " + room.getRoomNumber());
            binding.textRoomDetails.setText(room.getSharing() + " Sharing • Floor " + room.getFloor());
            
            int available = room.getAvailableSlots();
            String statusText;
            int statusColor;
            
            switch (room.getStatus()) {
                case "Available":
                    statusText = "🟢 " + available + " Available";
                    statusColor = R.color.available;
                    break;
                case "Full":
                    statusText = "🔴 Full";
                    statusColor = R.color.full;
                    break;
                case "Partial":
                    statusText = "🟡 " + available + " Available";
                    statusColor = R.color.partial;
                    break;
                default:
                    statusText = "🟢 " + available + " Available";
                    statusColor = R.color.available;
            }
            
            binding.textStatus.setText(statusText);
            
            // TODO: Show edit button only for Owner
            binding.btnEdit.setVisibility(View.GONE);
        }
    }
}

