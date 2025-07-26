package com.example.loginscreen;
import android.os.Bundle;
import android.widget.SearchView;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import java.util.ArrayList;
import java.util.List;

public class DonnerListActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    Adapter adapter;
    List<Model> modelList;
    DatabaseReference reference;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_donner_list);

        recyclerView = findViewById(R.id.recyclerview);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        modelList = new ArrayList<>();
        adapter = new Adapter(modelList, DonnerListActivity.this);
        recyclerView.setAdapter(adapter);

        reference = FirebaseDatabase.getInstance().getReference("UploadDB");
        AddDatabase();
    }

    private void AddDatabase() {
        reference.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                modelList.clear();

                for (DataSnapshot dataSnapshot : snapshot.getChildren()) {
                    String name = dataSnapshot.child("name").getValue(String.class);
                    String phone = dataSnapshot.child("phone").getValue(String.class);
                    String blood = dataSnapshot.child("blood group").getValue(String.class);

                    int image = chooseImage(blood);

                    if (name != null && phone != null) {
                        modelList.add(new Model(name, phone, image));
                    }
                }
                adapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(DonnerListActivity.this, "Network not available", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private int chooseImage(String blood) {
        if (blood == null) return R.drawable.ap;

        switch (blood) {
            case "A+": return R.drawable.ap;
            case "A-": return R.drawable.aneg;
            case "B+": return R.drawable.bneg;
            case "B-": return R.drawable.b;
            case "AB+": return R.drawable.abp;
            case "AB-": return R.drawable.abn;
            case "O+": return R.drawable.op;
            case "O-": return R.drawable.one;
            default: return R.drawable.ap;
        }
    }
}

