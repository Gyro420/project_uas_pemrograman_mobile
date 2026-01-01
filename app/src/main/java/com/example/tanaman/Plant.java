package com.example.tanaman; // <-- Sesuaikan dengan nama paket Anda

import android.os.Parcel;
import android.os.Parcelable;

// 1. Tambahkan 'implements Parcelable'
public class Plant implements Parcelable {
    private String name;
    private String type;
    private String price;
    private int imageResId; // Ini untuk menyimpan ID gambar (cth: R.drawable.tanaman1)

    public Plant(String name, String type, String price, int imageResId) {
        this.name = name;
        this.type = type;
        this.price = price;
        this.imageResId = imageResId;
    }

    // --- Kode yang dihasilkan secara otomatis dan dimodifikasi ---

    // 2. Constructor yang membaca dari Parcel
    protected Plant(Parcel in) {
        name = in.readString();
        type = in.readString();
        price = in.readString();
        imageResId = in.readInt();
    }

    // 3. CREATOR yang akan membuat objek dari Parcel
    public static final Creator<Plant> CREATOR = new Creator<Plant>() {
        @Override
        public Plant createFromParcel(Parcel in) {
            return new Plant(in);
        }

        @Override
        public Plant[] newArray(int size) {
            return new Plant[size];
        }
    };

    // --- Buat Getter untuk semua properti ---
    public String getName() { return name; }
    public String getType() { return type; }
    public String getPrice() { return price; }
    public int getImageResId() { return imageResId; }

    @Override
    public int describeContents() {
        return 0; // Biasanya 0, kecuali jika ada File Descriptor
    }

    // 4. Metode yang menulis data objek ke Parcel
    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(name);
        dest.writeString(type);
        dest.writeString(price);
        dest.writeInt(imageResId);
    }
}
