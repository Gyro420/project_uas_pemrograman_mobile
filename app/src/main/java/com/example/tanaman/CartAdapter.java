package com.example.tanaman;import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import java.util.Locale;

public class CartAdapter extends RecyclerView.Adapter<CartAdapter.CartViewHolder> {

    private final List<CartItem> cartItems;
    private OnCartItemClickListener listener;

    // Interface untuk listener klik, ini sudah benar
    public interface OnCartItemClickListener {
        void onIncreaseClick(int position);
        void onDecreaseClick(int position);
        void onRemoveClick(int position);
        void onCheckboxClick(int position, boolean isChecked);
    }

    public void setOnCartItemClickListener(OnCartItemClickListener listener) {
        this.listener = listener;
    }

    public CartAdapter(List<CartItem> cartItems) {
        this.cartItems = cartItems;
    }

    @NonNull
    @Override
    public CartViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Menggunakan layout item_cart.xml yang sudah benar
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_cart, parent, false);
        return new CartViewHolder(view, listener);
    }

    @Override
    public void onBindViewHolder(@NonNull CartViewHolder holder, int position) {
        CartItem currentItem = cartItems.get(position);

        // --- MENGHUBUNGKAN DATA KE VIEW ---
        holder.productName.setText(currentItem.getName());
        holder.productType.setText("| " + currentItem.getType()); // Menambahkan tipe produk
        holder.productPrice.setText(String.format(Locale.US, "$%.0f", currentItem.getPrice())); // Menghilangkan .00
        holder.productQuantity.setText(String.valueOf(currentItem.getQuantity()));
        holder.productImage.setImageResource(currentItem.getImageResId());

        // Atur status checkbox tanpa memicu listener berulang kali
        holder.productCheckbox.setOnCheckedChangeListener(null);
        holder.productCheckbox.setChecked(currentItem.isSelected());
        holder.productCheckbox.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (listener != null) {
                // Gunakan holder.getBindingAdapterPosition() untuk keamanan
                int currentPosition = holder.getBindingAdapterPosition();
                if (currentPosition != RecyclerView.NO_POSITION) {
                    listener.onCheckboxClick(currentPosition, isChecked);
                }
            }
        });
    }

    @Override
    public int getItemCount() {
        return cartItems.size();
    }


    // ================== ViewHolder Class ==================
    public static class CartViewHolder extends RecyclerView.ViewHolder {
        // Deklarasi View sesuai dengan item_cart.xml
        ImageView productImage;
        TextView productName, productType, productPrice, productQuantity, btnRemove;
        ImageButton btnIncrease, btnDecrease;
        CheckBox productCheckbox;

        public CartViewHolder(@NonNull View itemView, final OnCartItemClickListener listener) {
            super(itemView);

            // --- PERBAIKAN UTAMA: SINKRONISASI ID ---
            // Menggunakan ID yang benar dari file item_cart.xml
            productCheckbox = itemView.findViewById(R.id.checkbox_item);
            productImage = itemView.findViewById(R.id.iv_cart_item_image);
            productName = itemView.findViewById(R.id.tv_cart_item_name);
            productType = itemView.findViewById(R.id.tv_cart_item_type); // ID untuk tipe produk
            productPrice = itemView.findViewById(R.id.tv_cart_item_price);
            productQuantity = itemView.findViewById(R.id.tv_quantity);
            btnIncrease = itemView.findViewById(R.id.btn_increase_quantity);
            btnDecrease = itemView.findViewById(R.id.btn_decrease_quantity);
            btnRemove = itemView.findViewById(R.id.btn_remove);

            // Menambahkan garis bawah pada tombol "Remove"
            btnRemove.setPaintFlags(btnRemove.getPaintFlags() | Paint.UNDERLINE_TEXT_FLAG);

            // --- Menambahkan listener ke tombol (Kode ini sudah bagus) ---
            btnIncrease.setOnClickListener(v -> {
                if (listener != null) {
                    int position = getBindingAdapterPosition();
                    if (position != RecyclerView.NO_POSITION) {
                        listener.onIncreaseClick(position);
                    }
                }
            });

            btnDecrease.setOnClickListener(v -> {
                if (listener != null) {
                    int position = getBindingAdapterPosition();
                    if (position != RecyclerView.NO_POSITION) {
                        listener.onDecreaseClick(position);
                    }
                }
            });

            btnRemove.setOnClickListener(v -> {
                if (listener != null) {
                    int position = getBindingAdapterPosition();
                    if (position != RecyclerView.NO_POSITION) {
                        listener.onRemoveClick(position);
                    }
                }
            });
        }
    }
}
