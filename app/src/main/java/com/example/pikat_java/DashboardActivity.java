package com.example.pikat_java;

import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class DashboardActivity extends AppCompatActivity {

    private String username;
    private String status;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        TextView tvHeaderTitle = findViewById(R.id.tvHeaderTitle);
        LinearLayout btnLogout = findViewById(R.id.btnLogout);
        BottomNavigationView bottomNav = findViewById(R.id.bottomNav);

        // Ambil data dari LoginActivity
        username = getIntent().getStringExtra("USERNAME");
        status = getIntent().getStringExtra("STATUS");
        if (username == null || username.isEmpty()) username = "Pengguna";
        if (status == null || status.isEmpty()) status = "User";

        // Sesuaikan judul header
        tvHeaderTitle.setText(status.equals("Admin") ? "PIKAT Admin" : "PIKAT");

        // Tampilkan Fragment Beranda saat pertama dibuka
        tampilkanFragment(new BerandaFragment());

        // Pindah Fragment saat menu bawah diklik
        bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_beranda) {
                tampilkanFragment(new BerandaFragment());
                return true;
            } else if (id == R.id.nav_katalog) {
                tampilkanFragment(new KatalogFragment());
                return true;
            } else if (id == R.id.nav_profil) {
                tampilkanFragment(new ProfilFragment());
                return true;
            }
            return false;
        });

        // Tombol Logout kembali ke Login
        btnLogout.setOnClickListener(v -> {
            Intent intent = new Intent(DashboardActivity.this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });
    }

    // Kirim data username & status sekaligus ganti Fragment
    private void tampilkanFragment(Fragment fragment) {
        Bundle bundle = new Bundle();
        bundle.putString("USERNAME", username);
        bundle.putString("STATUS", status);
        fragment.setArguments(bundle);

        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragmentContainer, fragment)
                .commit();
    }
}