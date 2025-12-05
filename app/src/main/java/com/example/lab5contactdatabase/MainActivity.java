package com.example.lab5contactdatabase;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.AdapterView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private int selectedAvatar; // STORE SELECTED AVATAR ID THAT USER CHOSE

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Reference EditTexts
        EditText nameTxt = findViewById(R.id.editTextText);
        EditText dobTxt = findViewById(R.id.editTextText2);
        EditText emailTxt = findViewById(R.id.editTextText3);

        // Setup Spinner for avatars
        Spinner spinner = findViewById(R.id.spinnerAvatar);

        // Map spinner positions to drawable resource IDs
        final int[] avatarResIds = new int[]{
                R.drawable.abyssal,
                R.drawable.anubis,
                R.drawable.helios,
                R.drawable.reaper,
                R.drawable.ruins,
        };

        // Initialize selectedAvatar with default
        selectedAvatar = avatarResIds[0];

        // Spinner adapter using names for display
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this,
                R.array.avatar_names, // string-array defined in res/values/strings.xml
                android.R.layout.simple_spinner_item
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);

        // Listen for spinner selection
        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                selectedAvatar = avatarResIds[position];
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                selectedAvatar = avatarResIds[0]; // fallback
            }
        });

        // Setup Save button
        Button savebtn = findViewById(R.id.button);
        savebtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                saveDetails(nameTxt, dobTxt, emailTxt);
            }
        });
    }

    private void saveDetails(EditText nameTxt, EditText dobTxt, EditText emailTxt) {
        DatabaseHelper dbHelper = new DatabaseHelper(getApplicationContext());

        String name = nameTxt.getText().toString();
        String dob = dobTxt.getText().toString();
        String email = emailTxt.getText().toString();

        // Insert contact including avatar
        long personId = dbHelper.insertDetails(name, dob, email, selectedAvatar);

        Toast.makeText(this, "Person created with id: " + personId, Toast.LENGTH_LONG).show();

        // Open DetailsActivity
        startActivity(new Intent(this, DetailsActivity.class));
    }
}
