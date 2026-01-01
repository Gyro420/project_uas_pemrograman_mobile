package com.example.tanaman;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.tanaman.databinding.ActivityDetailBinding;
import java.text.NumberFormat;
import java.util.Locale;

public class DetailActivity extends AppCompatActivity {

    private ActivityDetailBinding binding;
    private int quantity = 1;
    private double pricePerItem = 0.0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityDetailBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Setup listener yang tidak bergantung pada data 'plant' terlebih dahulu
        binding.toolbar.setNavigationOnClickListener(v -> onBackPressed());
        binding.cartIcon.setOnClickListener(v -> {
            Intent intent = new Intent(DetailActivity.this, CartActivity.class);
            startActivity(intent);
        });

        Plant plant = getIntent().getParcelableExtra("EXTRA_PLANT");

        // --- PERBAIKAN UTAMA: Periksa jika 'plant' null ---
        if (plant == null) {
            // Jika tidak ada data, tampilkan pesan dan tutup activity
            Toast.makeText(this, "Gagal memuat detail tanaman.", Toast.LENGTH_LONG).show();
            finish(); // Ini akan mencegah layar hitam
            return;   // Hentikan eksekusi lebih lanjut dari onCreate()
        }

        // Mulai dari sini, kita bisa berasumsi 'plant' tidak null
        binding.productImage.setImageResource(plant.getImageResId());
        binding.productName.setText(plant.getName());
        binding.productPrice.setText(plant.getPrice());

        // --- PERBAIKAN: Periksa jika harga null atau kosong ---
        String priceString = plant.getPrice();
        if (priceString != null && !priceString.isEmpty()) {
            try {
                String cleanedPrice = priceString.replaceAll("[^\\d.]", "");
                if (!cleanedPrice.isEmpty()) {
                    this.pricePerItem = Double.parseDouble(cleanedPrice);
                }
            } catch (NumberFormatException e) {
                this.pricePerItem = 0.0; // Gagal parsing, set harga ke 0
            }
        }

        // Setup listener yang bergantung pada data 'plant'
        binding.btnAddToCart.setOnClickListener(v -> {
            if (quantity > 0) {
                CartItem newItem = new CartItem(
                        plant.getImageResId(),
                        plant.getName(),
                        plant.getType(),
                        this.pricePerItem,
                        this.quantity,
                        plant.getImageResId(),
                        true
                );
                CartManager.getInstance().addItem(newItem);
                Toast.makeText(this, quantity + " " + plant.getName() + "(s) added to cart", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Please select an item quantity", Toast.LENGTH_SHORT).show();
            }
        });

        binding.btnIncrease.setOnClickListener(v -> {
            quantity++;
            updateQuantityAndPrice();
        });

        binding.btnDecrease.setOnClickListener(v -> {
            if (quantity > 1) {
                quantity--;
                updateQuantityAndPrice();
            }
        });

        // Panggil update di akhir setelah semua inisialisasi selesai
        updateQuantityAndPrice();
    }

    private void updateQuantityAndPrice() {
        binding.quantityText.setText(String.valueOf(quantity));
        double subtotal = quantity * pricePerItem;
        // Menggunakan Locale Indonesia untuk format Rupiah, jika diinginkan
        // NumberFormat currencyFormat = NumberFormat.getCurrencyInstance(new Locale("in", "ID"));
        NumberFormat currencyFormat = NumberFormat.getCurrencyInstance(new Locale("en", "US"));
        currencyFormat.setMaximumFractionDigits(0);
        binding.subtotalPrice.setText(currencyFormat.format(subtotal));
    }
}
