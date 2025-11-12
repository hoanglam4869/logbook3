package com.example.logbook3;

import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.Calendar;

public class ContactAdapter extends RecyclerView.Adapter<ContactAdapter.ViewHolder> {

    private Context context;
    private ArrayList<Contact> contactList;
    private DatabaseHelper dbHelper;
    private int[] avatarRes = {R.drawable.avatar1, R.drawable.avatar2, R.drawable.avatar3};

    public ContactAdapter(Context context, ArrayList<Contact> contactList, DatabaseHelper dbHelper) {
        this.context = context;
        this.contactList = contactList;
        this.dbHelper = dbHelper;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_contact, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Contact contact = contactList.get(position);
        holder.name.setText(contact.getName());
        holder.dob.setText(contact.getDob());
        holder.email.setText(contact.getEmail());
        holder.avatar.setImageResource(contact.getAvatar());

        holder.btnDelete.setOnClickListener(v -> {
            new AlertDialog.Builder(context)
                    .setTitle("Delete Contact")
                    .setMessage("Are you sure you want to delete this contact?")
                    .setPositiveButton("Yes", (dialog, which) -> {
                        dbHelper.deleteContact(contact.getId());
                        contactList.remove(position);
                        notifyItemRemoved(position);
                    })
                    .setNegativeButton("No", null)
                    .show();
        });

        holder.btnEdit.setOnClickListener(v -> showEditDialog(contact, position));
    }

    private void showEditDialog(Contact contact, int position){
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle("Edit Contact");

        View view = LayoutInflater.from(context).inflate(R.layout.dialog_edit_contact, null);
        TextView etName = view.findViewById(R.id.etEditName);
        TextView etEmail = view.findViewById(R.id.etEditEmail);
        TextView tvDob = view.findViewById(R.id.tvEditDob);
        GridView gridEditAvatar = view.findViewById(R.id.gridEditAvatar);

        etName.setText(contact.getName());
        tvDob.setText(contact.getDob());
        etEmail.setText(contact.getEmail());

        AvatarAdapter avatarAdapter = new AvatarAdapter(context, avatarRes);
        int selectedIndex = 0;
        for (int i = 0; i < avatarRes.length; i++) {
            if (avatarRes[i] == contact.getAvatar()) {
                selectedIndex = i;
                break;
            }
        }
        avatarAdapter.setSelectedIndex(selectedIndex);
        gridEditAvatar.setAdapter(avatarAdapter);
        gridEditAvatar.setOnItemClickListener((parent, view1, pos, id) -> avatarAdapter.setSelectedIndex(pos));

        tvDob.setOnClickListener(v -> {
            final Calendar calendar = Calendar.getInstance();
            String[] parts = tvDob.getText().toString().split("/");
            int year = calendar.get(Calendar.YEAR);
            int month = calendar.get(Calendar.MONTH);
            int day = calendar.get(Calendar.DAY_OF_MONTH);
            if (parts.length == 3) {
                day = Integer.parseInt(parts[0]);
                month = Integer.parseInt(parts[1]) - 1;
                year = Integer.parseInt(parts[2]);
            }

            DatePickerDialog dialog = new DatePickerDialog(context,
                    (view2, y, m, d) -> tvDob.setText(String.format("%02d/%02d/%04d", d, m + 1, y)),
                    year, month, day);
            dialog.show();
        });

        builder.setView(view);
        builder.setPositiveButton("Update", (dialog, which) -> {
            int avatarSelected = avatarAdapter.getSelectedIndex();
            if (avatarSelected == -1) avatarSelected = 0;

            contact.setName(etName.getText().toString());
            contact.setDob(tvDob.getText().toString());
            contact.setEmail(etEmail.getText().toString());
            contact.setAvatar(avatarRes[avatarSelected]);

            dbHelper.updateContact(contact);
            contactList.set(position, contact);
            notifyItemChanged(position);
            Toast.makeText(context, "Updated", Toast.LENGTH_SHORT).show();
        });

        builder.setNegativeButton("Cancel", (dialog, which) -> dialog.dismiss());
        builder.show();
    }

    @Override
    public int getItemCount() {
        return contactList.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView name, dob, email;
        ImageView avatar;
        ImageButton btnEdit, btnDelete;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            name = itemView.findViewById(R.id.tvName);
            dob = itemView.findViewById(R.id.tvDob);
            email = itemView.findViewById(R.id.tvEmail);
            avatar = itemView.findViewById(R.id.ivAvatar);
            btnEdit = itemView.findViewById(R.id.btnEdit);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }
    }
}
