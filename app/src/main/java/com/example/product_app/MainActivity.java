package com.example.product_app;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnLogin = findViewById(R.id.btnLogin);
        TextView tvSignup = findViewById(R.id.tvSignup);

        btnLogin.setOnClickListener(v -> {
            // Direct login (no authentication for simplicity)
            startActivity(new Intent(MainActivity.this, Dashboard.class));
        });

        tvSignup.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, signup.class));
        });
    }
}
