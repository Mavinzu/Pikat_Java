package com.example.pikat_java;

import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

public class KatalogFragment extends Fragment {

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_katalog, container, false);

        EditText etKodeBuku = view.findViewById(R.id.etKodeBuku);
        Button btnValidasiHash = view.findViewById(R.id.btnValidasiHash);
        TextView tvHasilValidasi = view.findViewById(R.id.tvHasilValidasi);

        TextView tvHash1 = view.findViewById(R.id.tvHash1);
        TextView tvHash2 = view.findViewById(R.id.tvHash2);
        TextView tvHash3 = view.findViewById(R.id.tvHash3);

        // Hitung hash SHA-256 resmi untuk 3 buku terdaftar
        String hash1 = hitungSHA256("BK-001");
        String hash2 = hitungSHA256("BK-002");
        String hash3 = hitungSHA256("BK-003");

        // Tampilkan 16 karakter pertama hash di masing-masing kartu buku
        tvHash1.setText("SHA-256: " + hash1.substring(0, 16) + "...");
        tvHash2.setText("SHA-256: " + hash2.substring(0, 16) + "...");
        tvHash3.setText("SHA-256: " + hash3.substring(0, 16) + "...");

        // Klik kartu buku untuk mengisi kode secara cepat saat demo
        view.findViewById(R.id.cardBuku1).setOnClickListener(v -> etKodeBuku.setText("BK-001"));
        view.findViewById(R.id.cardBuku2).setOnClickListener(v -> etKodeBuku.setText("BK-002"));
        view.findViewById(R.id.cardBuku3).setOnClickListener(v -> etKodeBuku.setText("BK-003"));

        // Proses validasi saat tombol ditekan
        btnValidasiHash.setOnClickListener(v -> {
            String input = etKodeBuku.getText().toString().trim();
            tvHasilValidasi.setVisibility(View.VISIBLE);

            if (input.isEmpty()) {
                tvHasilValidasi.setTextColor(Color.parseColor("#C62828"));
                tvHasilValidasi.setText("Masukkan kode barcode terlebih dahulu.");
                return;
            }

            String hashInput = hitungSHA256(input);

            if (hashInput.equals(hash1)) {
                tampilkanValid(tvHasilValidasi, "Dasar Kriptografi & SHA-256", hashInput);
            } else if (hashInput.equals(hash2)) {
                tampilkanValid(tvHasilValidasi, "Arsitektur .NET & Sistem Informasi", hashInput);
            } else if (hashInput.equals(hash3)) {
                tampilkanValid(tvHasilValidasi, "Keamanan Perpustakaan Digital", hashInput);
            } else {
                tvHasilValidasi.setTextColor(Color.parseColor("#C62828"));
                tvHasilValidasi.setText(
                        "BARCODE ILEGAL!\n" +
                                "Hash SHA-256 tidak terdaftar di sistem PIKAT.\n" +
                                "Hash: " + hashInput.substring(0, 24) + "..."
                );
            }
        });

        return view;
    }

    private void tampilkanValid(TextView tv, String judulBuku, String hash) {
        tv.setTextColor(Color.parseColor("#2E7D32"));
        tv.setText(
                "VALID — Buku Terverifikasi!\n" +
                        "Judul: " + judulBuku + "\n" +
                        "Hash: " + hash.substring(0, 24) + "..."
        );
    }

    // Fungsi hashing SHA-256 asli bawaan Java
    private String hitungSHA256(String teks) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] bytes = digest.digest(teks.getBytes(StandardCharsets.UTF_8));
            StringBuilder hex = new StringBuilder();
            for (byte b : bytes) {
                hex.append(String.format("%02x", b));
            }
            return hex.toString();
        } catch (Exception e) {
            return "";
        }
    }
}