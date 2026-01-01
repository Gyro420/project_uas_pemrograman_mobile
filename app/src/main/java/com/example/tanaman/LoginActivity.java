package com.example.tanaman;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    private EditText etUsername;
    private EditText etPassword;
    private Button btnLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        // Inisialisasi view dari layout
        etUsername = findViewById(R.id.et_username);
        etPassword = findViewById(R.id.et_password);
        btnLogin = findViewById(R.id.btn_login);

        // Memberi garis bawah pada teks "Not now"


        // Listener untuk tombol Login
        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Panggil metode untuk validasi login
                validateLogin();
            }
        });

    }

    private void validateLogin() {
        String username = etUsername.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        // Cek jika username dan password kosong
        if (username.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Username and password cannot be empty", Toast.LENGTH_SHORT).show();
            return;
        }

        // Cek jika username dan password sesuai
        if (username.equals("admin") && password.equals("admin")) {
            Toast.makeText(this, "Login Successful!", Toast.LENGTH_SHORT).show();
            // Jika sukses, pindah ke MainActivity
            navigateToMainActivity();
        } else {
            // Jika gagal, tampilkan pesan error
            Toast.makeText(this, "Invalid username or password", Toast.LENGTH_SHORT).show();
        }
    }

    private void navigateToMainActivity() {
        // Buat intent untuk berpindah dari LoginActivity ke MainActivity
        Intent intent = new Intent(LoginActivity.this, MainActivity.class);
        startActivity(intent);
        // Selesaikan LoginActivity agar pengguna tidak bisa kembali ke sini dengan tombol back
        finish();
    }
}
