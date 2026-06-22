package com.example.linearlayoutapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText etEmail, etPassword;
    private Button btnLogin;
    private TextView tvMessage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        tvMessage = findViewById(R.id.tvMessage);

        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String email = etEmail.getText().toString().trim();
                String password = etPassword.getText().toString().trim();

                if (email.isEmpty() || password.isEmpty()) {
                    tvMessage.setText("Email dan kata sandi harus diisi!");
                } else if (email.equals("admin@example.com") && password.equals("123456")) {
                    tvMessage.setText("Login berhasil! Selamat datang.");
                    tvMessage.setTextColor(getColor(android.R.color.holo_green_dark));
                } else {
                    tvMessage.setText("Email atau kata sandi salah!");
                    tvMessage.setTextColor(getColor(android.R.color.holo_red_dark));
                }
            }
        });
    }
}