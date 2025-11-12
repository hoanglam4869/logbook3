package com.example.logbook3;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.GridView;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.Calendar;

public class MainActivity extends AppCompatActivity {

    EditText etName, etEmail;
    TextView tvDob;
    GridView gridAvatar;
    Button btnAdd;
    RecyclerView rvContacts;
    DatabaseHelper dbHelper;
    ContactAdapter adapter;
    ArrayList<Contact> contactList;
    int[] avatarRes = {R.drawable.avatar1, R.drawable.avatar2, R.drawable.avatar3};
    AvatarAdapter avatarAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        tvDob = findViewById(R.id.tvDob);
        gridAvatar = findViewById(R.id.gridAvatar);
        btnAdd = findViewById(R.id.btnAdd);
        rvContacts = findViewById(R.id.rvContacts);

        tvDob.setOnClickListener(v -> {
            final Calendar calendar = Calendar.getInstance();
            int year = calendar.get(Calendar.YEAR);
            int month = calendar.get(Calendar.MONTH);
            int day = calendar.get(Calendar.DAY_OF_MONTH);
            DatePickerDialog dialog = new DatePickerDialog(this,
                    (view, y, m, d) -> tvDob.setText(String.format("%02d/%02d/%04d", d, m + 1, y)),
                    year, month, day);
            dialog.show();
        });

        avatarAdapter = new AvatarAdapter(this, avatarRes);
        gridAvatar.setAdapter(avatarAdapter);
        gridAvatar.setOnItemClickListener((parent, view, position, id) -> avatarAdapter.setSelectedIndex(position));

        dbHelper = new DatabaseHelper(this);
        contactList = dbHelper.getAllContacts();
        adapter = new ContactAdapter(this, contactList, dbHelper);
        rvContacts.setLayoutManager(new LinearLayoutManager(this));
        rvContacts.setAdapter(adapter);

        btnAdd.setOnClickListener(v -> {
            String name = etName.getText().toString();
            String dob = tvDob.getText().toString();
            String email = etEmail.getText().toString();
            int selected = avatarAdapter.getSelectedIndex();

            if (name.isEmpty() || dob.isEmpty() || email.isEmpty() || selected == -1) {
                Toast.makeText(this, "Please fill all fields and select an avatar", Toast.LENGTH_SHORT).show();
                return;
            }

            Contact contact = new Contact(name, dob, email, avatarRes[selected]);
            dbHelper.addContact(contact);

            contactList.clear();
            contactList.addAll(dbHelper.getAllContacts());
            adapter.notifyDataSetChanged();

            etName.setText("");
            etEmail.setText("");
            tvDob.setText("");
            avatarAdapter.setSelectedIndex(-1);
        });
    }
}
