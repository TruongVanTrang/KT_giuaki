package com.example.kt_gk;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;


public class MainActivity extends AppCompatActivity {

    Button btnSend;
    EditText editname, edittuoi;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        btnSend = findViewById(R.id.btnSend);
        editname = findViewById(R.id.editMame);
        edittuoi = findViewById(R.id.editAge);

        btnSend.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String name = editname.getText().toString();
                String tuoi = edittuoi.getText().toString();

                int age = Integer.parseInt(tuoi);

                Intent sendintent = new Intent(MainActivity.this, DislpayActivity.class);
                sendintent.putExtra("name", name);
                sendintent.putExtra("tuoi", age);
                startActivity(sendintent);
            }
        });
    }
}