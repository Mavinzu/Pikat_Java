package com.example.pikat_java;
import android.graphics.Paint;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        TextView tvKembaliLogin = findViewById(R.id.tvKembaliLogin);
        tvKembaliLogin.setPaintFlags(tvKembaliLogin.getPaintFlags() | Paint.UNDERLINE_TEXT_FLAG);

        // Kembali ke halaman Login
        tvKembaliLogin.setOnClickListener(v -> finish());
    }
}