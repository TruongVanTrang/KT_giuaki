package com.example.kt_gk;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class DislpayActivity extends AppCompatActivity {

    Button back;
    TextView tvShow;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_display);
        back = findViewById(R.id.btnBack);
        tvShow = findViewById(R.id.tvShow);

        String name = getIntent().getStringExtra("name");
        Integer tuoi=getIntent().getIntExtra("tuoi", 0); tvShow.setText("Họ tên: " + name + "\n Tuổi: " + tuoi);
        back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent backintent= new Intent(DislpayActivity.this, MainActivity.class);
                startActivity(backintent);
            }
        });

    }
}