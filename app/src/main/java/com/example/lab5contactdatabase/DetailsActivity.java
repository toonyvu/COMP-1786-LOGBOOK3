package com.example.lab5contactdatabase;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class DetailsActivity extends AppCompatActivity {

    // Getting the contact adapter and database methods.
    private ContactAdapter adapter;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_details);

        dbHelper = new DatabaseHelper(this);

        //Set the recycler view
        RecyclerView recyclerView = findViewById(R.id.detailsRecycler);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Get all contacts on database and populate them into the adapter.
        List<Contact> list = dbHelper.getAllContacts();
        adapter = new ContactAdapter(list);
        recyclerView.setAdapter(adapter);

        Button btnAddMore = findViewById(R.id.btnAddMore);
        Button btnDeleteAll = findViewById(R.id.btnDeleteAll);

        // Go back to MainActivity
        btnAddMore.setOnClickListener(v ->
                startActivity(new Intent(this, MainActivity.class)));

        // Delete all profiles
        btnDeleteAll.setOnClickListener(v -> {
            dbHelper.deleteAllContacts();

            Toast.makeText(this, "All profiles deleted", Toast.LENGTH_SHORT).show();

            // Refresh list
            adapter.updateList(dbHelper.getAllContacts());
        });
    }
}
