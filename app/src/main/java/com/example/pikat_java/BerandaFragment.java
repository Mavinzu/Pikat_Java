package com.example.pikat_java;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.Fragment;

public class BerandaFragment extends Fragment {

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_beranda, container, false);

        TextView tvNama = view.findViewById(R.id.tvNama);
        TextView tvStatus = view.findViewById(R.id.tvStatus);
        TextView tvBadgeAkses = view.findViewById(R.id.tvBadgeAkses);
        TextView tvInfoAkses = view.findViewById(R.id.tvInfoAkses);
        TextView tvJudulCatatan = view.findViewById(R.id.tvJudulCatatan);
        TextView tvIsiCatatan = view.findViewById(R.id.tvIsiCatatan);
        ImageView ivStatusIcon = view.findViewById(R.id.ivStatusIcon);

        LinearLayout layoutFiturUser = view.findViewById(R.id.layoutFiturUser);
        LinearLayout layoutFiturAdmin = view.findViewById(R.id.layoutFiturAdmin);

        String username = "Pengguna";
        String status = "User";

        if (getArguments() != null) {
            username = getArguments().getString("USERNAME", "Pengguna");
            status = getArguments().getString("STATUS", "User");
        }

        tvNama.setText(username);
        tvStatus.setText(status);

        if (status.equals("Admin")) {
            tvBadgeAkses.setText("Akses Penuh");
            tvBadgeAkses.setBackgroundResource(R.drawable.bg_badge_gray);
            ivStatusIcon.setImageResource(R.drawable.ic_shield);
            tvInfoAkses.setText("Sebagai Admin, Anda dapat mengelola buku, memindai pengembalian, dan melihat analitik.");

            layoutFiturUser.setVisibility(View.GONE);
            layoutFiturAdmin.setVisibility(View.VISIBLE);

            tvJudulCatatan.setText("Keamanan Barcode Hash");
            tvIsiCatatan.setText("Sistem hanya memvalidasi kode QR/barcode dengan hash SHA-256 resmi.");
        } else {
            tvBadgeAkses.setText("Akses Terbatas");
            tvBadgeAkses.setBackgroundResource(R.drawable.bg_badge_yellow);
            ivStatusIcon.setImageResource(R.drawable.ic_group);
            tvInfoAkses.setText("Sebagai User, Anda dapat melihat katalog buku, mengajukan pinjaman, dan memantau tren baca.");

            layoutFiturUser.setVisibility(View.VISIBLE);
            layoutFiturAdmin.setVisibility(View.GONE);

            tvJudulCatatan.setText("Fitur Admin Dibatasi");
            tvIsiCatatan.setText("Pengelolaan data buku dan pemindaian pengembalian hanya dapat diakses oleh Admin.");
        }

        // Aksi klik singkat pada kartu fitur
        setKlik(view, R.id.cardUserKatalog, "Membuka Katalog Buku");
        setKlik(view, R.id.cardUserPinjaman, "Membuka Pinjaman Saya");
        setKlik(view, R.id.cardUserTren, "Membuka Tren Populer");
        setKlik(view, R.id.cardAdminKelola, "Membuka Kelola Buku");
        setKlik(view, R.id.cardAdminScan, "Membuka Scan Kembali");
        setKlik(view, R.id.cardAdminBarcode, "Membuka Buat Barcode");
        setKlik(view, R.id.cardAdminPinjam, "Membuka Peminjaman");
        setKlik(view, R.id.cardAdminAnalitik, "Membuka Analitik Tren");
        setKlik(view, R.id.cardAdminPengaturan, "Membuka Pengaturan");

        return view;
    }

    private void setKlik(View root, int id, String pesan) {
        root.findViewById(id).setOnClickListener(v ->
                Toast.makeText(getContext(), pesan, Toast.LENGTH_SHORT).show());
    }
}