package com.example.loginscreen;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class Login extends AppCompatActivity {

    TextView gmail,password;
    CardView login;
    DatabaseReference reference;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);

        reference= FirebaseDatabase.getInstance().getReference("UploadDB");

        gmail=findViewById(R.id.gmail);
        password=findViewById(R.id.password);
        login=findViewById(R.id.login);
        login.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                LoginFromUser();
            }
        });
    }
    private void LoginFromUser(){

        String gmail_text,password_text;

        View dialogView = LayoutInflater.from(Login.this).inflate(R.layout.dialog_box, null);
        AlertDialog.Builder builder = new AlertDialog.Builder(Login.this);
        builder.setView(dialogView);
        AlertDialog dialog = builder.create();
        dialog.show();

        gmail_text= gmail.getText().toString().trim();
        password_text = password.getText().toString().trim();


        reference.addValueEventListener(new ValueEventListener() {
            int s=0;
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {


                for (DataSnapshot userSnap : snapshot.getChildren()) {

                    String dbEmail = userSnap.child("gmail").getValue(String.class);
                    String dbPass = userSnap.child("password").getValue(String.class);

                    if (gmail_text.equals(dbEmail) && password_text.equals(dbPass)) {

                        s=1;
                        break;
                    }
                }

                if (s==1) {
                    Toast.makeText(Login.this, "Login Successful", Toast.LENGTH_SHORT).show();
                    dialog.dismiss();
                    startActivity(new Intent(Login.this, HomePage.class));

                } else {
                    dialog.dismiss();
                    Toast.makeText(Login.this, "Invalid User", Toast.LENGTH_SHORT).show();
                }
            }
            @Override
            public void onCancelled(@NonNull DatabaseError error) {

                Toast.makeText(Login.this, " "+"serverProblem", Toast.LENGTH_SHORT).show();
            }
        });
    }

}