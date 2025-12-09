package com.example.product_app;

import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class Dashboard extends AppCompatActivity {

    LinearLayout productContainer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        Button btnAddProduct = findViewById(R.id.btnAddProduct);
        productContainer = findViewById(R.id.productContainer);

        // Add one sample product at start
        addProduct("Wireless Headphones", "KSh 4,500");

        btnAddProduct.setOnClickListener(v ->
                addProduct("New Product", "KSh 1,000")
        );
    }

    private void addProduct(String name, String price) {

        // Parent layout (horizontal)
        LinearLayout productLayout = new LinearLayout(this);
        productLayout.setOrientation(LinearLayout.HORIZONTAL);
        productLayout.setPadding(12, 12, 12, 12);
        productLayout.setBackgroundColor(Color.parseColor("#EEEEEE"));
        productLayout.setGravity(Gravity.CENTER_VERTICAL);

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                );
        params.setMargins(0, 0, 0, 12);
        productLayout.setLayoutParams(params);

        // Image
        ImageView imageView = new ImageView(this);
        imageView.setImageResource(android.R.drawable.ic_menu_gallery);
        LinearLayout.LayoutParams imgParams =
                new LinearLayout.LayoutParams(60, 60);
        imageView.setLayoutParams(imgParams);

        // Description
        TextView tvName = new TextView(this);
        tvName.setText(name);
        tvName.setPadding(12, 0, 12, 0);
        LinearLayout.LayoutParams textParams =
                new LinearLayout.LayoutParams(0,
                        LinearLayout.LayoutParams.WRAP_CONTENT, 1);
        tvName.setLayoutParams(textParams);

        // Price
        TextView tvPrice = new TextView(this);
        tvPrice.setText(price);
        tvPrice.setTextColor(Color.parseColor("#2E7D32"));
        tvPrice.setPadding(12, 0, 12, 0);

        // Delete Button
        Button btnDelete = new Button(this);
        btnDelete.setText("X");

        btnDelete.setOnClickListener(v ->
                productContainer.removeView(productLayout)
        );

        // Add views to product layout
        productLayout.addView(imageView);
        productLayout.addView(tvName);
        productLayout.addView(tvPrice);
        productLayout.addView(btnDelete);

        // Add product layout to container
        productContainer.addView(productLayout);
    }
}
