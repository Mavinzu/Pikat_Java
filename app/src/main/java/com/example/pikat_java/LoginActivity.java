package com.example.pikat_java;

import android.content.Intent;
import android.graphics.Paint;
import android.os.Bundle;
import android.text.InputType;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    private boolean isPasswordVisible = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        EditText etUsername = findViewById(R.id.etUsername);
        EditText etPassword = findViewById(R.id.etPassword);
        ImageView ivTogglePassword = findViewById(R.id.ivTogglePassword);
        Spinner spStatus = findViewById(R.id.spStatus);
        Button btnLogin = findViewById(R.id.btnLogin);
        Button btnReset = findViewById(R.id.btnReset);
        TextView tvBuatAkun = findViewById(R.id.tvBuatAkun);

        // Garis bawah pada teks "Buat disini"
        tvBuatAkun.setPaintFlags(tvBuatAkun.getPaintFlags() | Paint.UNDERLINE_TEXT_FLAG);

        // Isi pilihan dropdown Status
        String[] statusList = {"Pilih status (Admin / User)", "Admin", "User"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item, statusList);
        spStatus.setAdapter(adapter);

        // Tampilkan / sembunyikan password saat ikon mata diklik
        ivTogglePassword.setOnClickListener(v -> {
            if (isPasswordVisible) {
                etPassword.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
            } else {
                etPassword.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);
            }
            isPasswordVisible = !isPasswordVisible;
            etPassword.setSelection(etPassword.getText().length());
        });

        // Tombol Login
        btnLogin.setOnClickListener(v -> {
            String username = etUsername.getText().toString().trim();
            String password = etPassword.getText().toString().trim();
            String status = spStatus.getSelectedItem().toString();

            if (username.isEmpty() || password.isEmpty() || spStatus.getSelectedItemPosition() == 0) {
                Toast.makeText(this, "Lengkapi semua data terlebih dahulu", Toast.LENGTH_SHORT).show();
            } else {
                Intent intent = new Intent(LoginActivity.this, DashboardActivity.class);
                intent.putExtra("USERNAME", username);
                intent.putExtra("STATUS", status);
                startActivity(intent);
                finish();
            }
        });

        // Tombol Reset: kosongkan semua input
        btnReset.setOnClickListener(v -> {
            etUsername.setText("");
            etPassword.setText("");
            spStatus.setSelection(0);
        });

        // Pindah ke halaman Register
        tvBuatAkun.setOnClickListener(v -> {
            Intent intent = new Intent(LoginActivity.this, RegisterActivity.class);
            startActivity(intent);
        });
    }
}