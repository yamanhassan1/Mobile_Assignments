package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class DetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        TextView tvDetailTitle = findViewById(R.id.tvDetailTitle);
        TextView tvDetailCategory = findViewById(R.id.tvDetailCategory);
        TextView tvDetailAmount = findViewById(R.id.tvDetailAmount);
        Button btnDelete = findViewById(R.id.btnDelete);
        DatabaseHelper db = new DatabaseHelper(this);

        int id = getIntent().getIntExtra("id", -1);
        String title = getIntent().getStringExtra("title");
        String category = getIntent().getStringExtra("category");
        double amount = getIntent().getDoubleExtra("amount", 0);

        tvDetailTitle.setText(title);
        tvDetailCategory.setText("Category: " + category);
        tvDetailAmount.setText("Amount: Rs. " + amount);

        btnDelete.setOnClickListener(v -> {
            new AlertDialog.Builder(this)
                    .setTitle("Delete Expense")
                    .setMessage("Are you sure you want to delete this?")
                    .setPositiveButton("Yes", (dialog, which) -> {
                        db.deleteExpense(id);
                        finish();
                    })
                    .setNegativeButton("No", null)
                    .show();
        });
    }
}
