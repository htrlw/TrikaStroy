package com.example.trikastroy;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ProfileActivity extends AppCompatActivity {

    TextView tvBack;
    TextView tvFullname;
    TextView tvRole;

    TextView tvEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        tvBack = findViewById(R.id.tvBack);
        tvFullname = findViewById(R.id.tvFullname);
        tvEmail = findViewById(R.id.tvEmail);
        tvRole = findViewById(R.id.tvRole);

        String fullname =
                getIntent().getStringExtra(
                        "fullname"
                );

        String email =
                getIntent().getStringExtra(
                        "email");

        String role =
                getIntent().getStringExtra(
                        "role"
                );

        tvFullname.setText(
                "ФИО: " + fullname
        );

        tvEmail.setText(
                "Email: " + email
        );

        tvRole.setText(
                "Роль: " + role
        );

        tvBack.setOnClickListener(v -> finish());
    }
}