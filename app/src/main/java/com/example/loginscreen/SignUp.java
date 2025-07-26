package com.example.loginscreen;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.HashMap;

public class SignUp extends AppCompatActivity {

    CardView signUp;
    TextView name,gmail,password,phone,blood;
    DatabaseReference reference;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_sign_up);

        reference= FirebaseDatabase.getInstance().getReference("UploadDB");

        signUp=findViewById(R.id.signup);
        name=findViewById(R.id.name);
        gmail=findViewById(R.id.gmail);
        password=findViewById(R.id.password);
        phone=findViewById(R.id.phone);
        blood=findViewById(R.id.blood);

        signUp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SignUpFromUser();
            }

        });
    }
    private void SignUpFromUser() {

        String name_text=name.getText().toString();
        String gmail_text=gmail.getText().toString();
        String phone_text=phone.getText().toString();
        String password_text=password.getText().toString();
        String blood_text=blood.getText().toString();

        if(name_text.isEmpty()||gmail_text.isEmpty()||phone_text.isEmpty()||password_text.isEmpty()||blood_text.isEmpty()){
            Toast.makeText(this, "Write Text", Toast.LENGTH_SHORT).show();
        }


        View dialogView = LayoutInflater.from(SignUp.this).inflate(R.layout.dialog_box, null);
        AlertDialog.Builder builder = new AlertDialog.Builder(SignUp.this);
        builder.setView(dialogView);
        AlertDialog dialog = builder.create();
        dialog.show();


        HashMap<String, String> userMap = new HashMap<>();
        userMap.put("name", name_text);
        userMap.put("gmail",gmail_text);
        userMap.put("phone",phone_text);
        userMap.put("password",password_text);
        userMap.put("blood group",blood_text);


        reference.child(reference.push().getKey()).setValue(userMap).addOnCompleteListener(task -> {
            if (task.isSuccessful()) {
                dialog.dismiss();
                Toast.makeText(this, "Sign Up Successful", Toast.LENGTH_SHORT).show();
                onBackPressed();
                finish();
            }
        });
    }

    }
