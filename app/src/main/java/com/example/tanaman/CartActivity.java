package com.example.tanaman;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.button.MaterialButton;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class CartActivity extends AppCompatActivity {

    private RecyclerView recyclerViewCart;
    private CartAdapter cartAdapter;
    private List<CartItem> cartItems;
    private TextView tvSubtotal;
    private TextView emptyCartMessage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);

        // --- PERBAIKAN 1: Inisialisasi semua View ---
        MaterialToolbar cartToolbar = findViewById(R.id.cartToolbar);
        recyclerViewCart = findViewById(R.id.recyclerViewCart);
        tvSubtotal = findViewById(R.id.tvSubtotal);
        emptyCartMessage = findViewById(R.id.emptyCartMessage);

        // Setup tombol kembali di toolbar
        cartToolbar.setNavigationOnClickListener(v -> finish());

        // Setup data dan adapter
        setupRecyclerView();
        setupAdapterListener();
        updateSubtotal();
        checkEmptyCart();

        // Inisialisasi dan tambahkan listener untuk tombol Checkout
        MaterialButton btnCheckout = findViewById(R.id.btnProceedToCheckout);
        btnCheckout.setOnClickListener(v -> {
            boolean hasSelectedItem = false;
            for (CartItem item : cartItems) {
                if (item.isSelected()) {
                    hasSelectedItem = true;
                    break;
                }
            }

            if (hasSelectedItem) {
                Toast.makeText(CartActivity.this, "Berhasil Checkout", Toast.LENGTH_LONG).show();

                List<CartItem> itemsToRemove = new ArrayList<>();
                for (CartItem item : cartItems) {
                    if (item.isSelected()) {
                        itemsToRemove.add(item);
                    }
                }
                CartManager.getInstance().getCartItems().removeAll(itemsToRemove);

                Intent intent = new Intent(CartActivity.this, MainActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                startActivity(intent);
                finish();
            } else {
                Toast.makeText(CartActivity.this, "Pilih setidaknya satu item untuk checkout", Toast.LENGTH_SHORT).show();
            }
        }); // <-- PERBAIKAN 2: Kurung kurawal untuk listener ditutup di sini

    } // <-- PERBAIKAN 3: Kurung kurawal untuk onCreate ditutup di sini

    // --- PERBAIKAN 4: Semua metode dipindahkan ke luar onCreate ---

    private void setupRecyclerView() {
        cartItems = CartManager.getInstance().getCartItems();
        cartAdapter = new CartAdapter(cartItems);
        recyclerViewCart.setLayoutManager(new LinearLayoutManager(this));
        recyclerViewCart.setAdapter(cartAdapter);
    }

    private void setupAdapterListener() {
        cartAdapter.setOnCartItemClickListener(new CartAdapter.OnCartItemClickListener() {
            @Override
            public void onIncreaseClick(int position) {
                CartItem item = cartItems.get(position);
                item.setQuantity(item.getQuantity() + 1);
                cartAdapter.notifyItemChanged(position);
                updateSubtotal();
            }

            @Override
            public void onDecreaseClick(int position) {
                CartItem item = cartItems.get(position);
                if (item.getQuantity() > 1) {
                    item.setQuantity(item.getQuantity() - 1);
                    cartAdapter.notifyItemChanged(position);
                    updateSubtotal();
                }
            }

            @Override
            public void onRemoveClick(int position) {
                CartManager.getInstance().getCartItems().remove(cartItems.get(position));
                setupRecyclerView(); // Muat ulang data dari CartManager
                updateSubtotal();
                checkEmptyCart();
                Toast.makeText(CartActivity.this, "Item dihapus", Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onCheckboxClick(int position, boolean isChecked) {
                cartItems.get(position).setSelected(isChecked);
                updateSubtotal();
            }
        });
    }

    private void updateSubtotal() {
        double subtotal = 0;
        for (CartItem item : cartItems) {
            if (item.isSelected()) {
                subtotal += item.getPrice() * item.getQuantity();
            }
        }
        tvSubtotal.setText(String.format(Locale.US, "$%.0f", subtotal));
    }

    private void checkEmptyCart() {
        if (cartItems.isEmpty()) {
            recyclerViewCart.setVisibility(View.GONE);
            emptyCartMessage.setVisibility(View.VISIBLE);
        } else {
            recyclerViewCart.setVisibility(View.VISIBLE);
            emptyCartMessage.setVisibility(View.GONE);
        }
    }
}
