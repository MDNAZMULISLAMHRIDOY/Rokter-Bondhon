package com.example.loginscreen;

import android.content.Intent;
import android.os.Bundle;
import android.view.Display;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class HomePage extends AppCompatActivity {
    CardView donner,pharmacy,hospital,map,ifrc,red;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_home_page);

        FindId();
        Onclick();

    }
    private void FindId(){

        donner=findViewById(R.id.donner);
        pharmacy=findViewById(R.id.pharmacy);
        hospital=findViewById(R.id.hospital);
        map=findViewById(R.id.map);
        ifrc=findViewById(R.id.ifrc);
        red=findViewById(R.id.red);
    }
    private void Onclick(){

        donner.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(HomePage.this, DonnerListActivity.class));
            }
        });

      pharmacy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(HomePage.this,Pharmacy.class));
            }
        });

       hospital.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(HomePage.this,Hospital.class));
            }
        });

       map.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(HomePage.this,Map.class));
            }
        });

        ifrc.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(HomePage.this,IFRC.class));
            }
        });

       red.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(HomePage.this,Red.class));
            }
        });

    }
}