package com.example.tanaman;

import android.view.LayoutInflater;import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class PlantAdapter extends RecyclerView.Adapter<PlantAdapter.PlantViewHolder> {

    private List<Plant> plantList;
    private OnItemClickListener listener; // <-- Tambahkan ini

    // --- Interface untuk menangani klik ---
    public interface OnItemClickListener {
        void onItemClick(Plant plant);
    }

    // --- Ubah konstruktor untuk menerima listener ---
    public PlantAdapter(List<Plant> plantList, OnItemClickListener listener) {
        this.plantList = plantList;
        this.listener = listener; // <-- Tambahkan ini
    }

    @NonNull
    @Override
    public PlantViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_plant, parent, false);
        return new PlantViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PlantViewHolder holder, int position) {
        Plant plant = plantList.get(position);
        holder.bind(plant, listener); // <-- Panggil metode bind
    }

    @Override
    public int getItemCount() {
        return plantList.size();
    }

    public void updateData(List<Plant> newPlantList) {
        this.plantList = newPlantList;
        notifyDataSetChanged();
    }

    static class PlantViewHolder extends RecyclerView.ViewHolder {
        ImageView plantImage;
        TextView plantName, plantType, plantPrice;

        public PlantViewHolder(@NonNull View itemView) {
            super(itemView);
            plantImage = itemView.findViewById(R.id.ivPlantImage); // Ganti dengan ID Anda
            plantName = itemView.findViewById(R.id.tvPlantName); // Ganti dengan ID Anda
            plantType = itemView.findViewById(R.id.tvPlantType); // Ganti dengan ID Anda
            plantPrice = itemView.findViewById(R.id.tvPlantPrice); // Ganti dengan ID Anda
        }

        // --- Metode untuk binding data dan listener ---
        public void bind(final Plant plant, final OnItemClickListener listener) {
            plantImage.setImageResource(plant.getImageResId());
            plantName.setText(plant.getName());
            plantType.setText(plant.getType());
            plantPrice.setText(plant.getPrice());

            // --- Atur listener klik pada seluruh item view ---
            itemView.setOnClickListener(v -> listener.onItemClick(plant));
        }
    }
}
