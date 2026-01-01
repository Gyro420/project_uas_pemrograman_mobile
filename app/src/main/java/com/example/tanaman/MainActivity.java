package com.example.tanaman;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import com.example.tanaman.databinding.ActivityMainBinding;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class MainActivity extends AppCompatActivity implements PlantAdapter.OnItemClickListener {

    private final List<Plant> allPlantDataList = new ArrayList<>();
    private PlantAdapter adapter;
    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Langsung isi data ke dalam list
        populatePlantData();

        // Siapkan RecyclerView dan Adapter
        adapter = new PlantAdapter(allPlantDataList, this); // Mengirim list secara langsung
        binding.rvPlants.setLayoutManager(new GridLayoutManager(this, 2));
        binding.rvPlants.setAdapter(adapter);

        // Listener untuk Filter Chip yang lebih aman
        binding.chipGroup.setOnCheckedChangeListener((group, checkedId) -> {
            if (checkedId == R.id.chipAll) {
                adapter.updateData(allPlantDataList);
            } else if (checkedId == R.id.chipNew) {
                filterData("New");
            } else if (checkedId == R.id.chipOutdoor) {
                filterData("Outdoor");
            } else if (checkedId == R.id.chipIndoor) {
                filterData("Indoor");
            } else {
                // Kasus default jika tidak ada chip yang dipilih
                adapter.updateData(allPlantDataList);
            }
        });

        // Listener untuk Chip Keranjang
        binding.chipCart.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, CartActivity.class);
            startActivity(intent);
        });

        // Inisialisasi tampilan chip keranjang saat pertama kali dibuat
        updateCartChip();
    }

    private void populatePlantData() {
        allPlantDataList.add(new Plant("Spider Plant", "New", "$250", R.drawable.tanaman1));
        allPlantDataList.add(new Plant("Song of India", "New", "$300", R.drawable.tanaman2));
        allPlantDataList.add(new Plant("Lucky Bamboo", "Indoor", "$150", R.drawable.tanaman3));
        allPlantDataList.add(new Plant("Boston Fern", "Outdoor", "$200", R.drawable.tanaman4));
        allPlantDataList.add(new Plant("Areca Palm", "Indoor", "$400", R.drawable.tanaman5));
        allPlantDataList.add(new Plant("Snake Plant", "Outdoor", "$275", R.drawable.tanaman6));
        allPlantDataList.add(new Plant("ZZ Plant", "Indoor", "$350", R.drawable.tanaman7));
        allPlantDataList.add(new Plant("Peace Lily", "Outdoor", "$180", R.drawable.tanaman8));
    }

    @Override
    public void onItemClick(Plant plant) {
        Intent intent = new Intent(this, DetailActivity.class);
        intent.putExtra("EXTRA_PLANT", plant);
        startActivity(intent);
    }

    private void filterData(String type) {
        List<Plant> filteredList = allPlantDataList.stream()
                .filter(plant -> plant.getType().equalsIgnoreCase(type))
                .collect(Collectors.toList());
        adapter.updateData(filteredList);
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Perbarui jumlah item di keranjang setiap kali activity ini kembali aktif
        updateCartChip();
    }

    private void updateCartChip() {
        int itemCount = CartManager.getInstance().getCartItems().size();
        if (itemCount > 0) {
            binding.chipCart.setText(String.format("Cart (%d)", itemCount));
        } else {
            binding.chipCart.setText("Cart");
        }
    }
}
