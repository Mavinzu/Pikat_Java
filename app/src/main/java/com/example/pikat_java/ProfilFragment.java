package com.example.pikat_java;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;

public class ProfilFragment extends Fragment {

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_profil, container, false);

        TextView tvProfilNama = view.findViewById(R.id.tvProfilNama);
        TextView tvProfilStatus = view.findViewById(R.id.tvProfilStatus);
        TextView tvDetailAkun = view.findViewById(R.id.tvDetailAkun);

        if (getArguments() != null) {
            String username = getArguments().getString("USERNAME", "Pengguna");
            String status = getArguments().getString("STATUS", "User");

            tvProfilNama.setText(username);
            tvProfilStatus.setText("Status: " + status);
            tvDetailAkun.setText(
                    "Username: " + username + "\n" +
                            "Hak Akses: " + (status.equals("Admin") ? "Akses Penuh (Admin)" : "Akses Terbatas (User)") + "\n" +
                            "Sistem: PIKAT v1.0 (Validasi SHA-256)"
            );
        }

        return view;
    }
}