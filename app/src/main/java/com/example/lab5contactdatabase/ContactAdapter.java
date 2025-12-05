package com.example.lab5contactdatabase;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ContactAdapter extends RecyclerView.Adapter<ContactAdapter.ViewHolder> {

    private List<Contact> list;

    public ContactAdapter(List<Contact> list) {
        this.list = list;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.row_contact, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Contact c = list.get(position);
        holder.name.setText(c.getName());
        holder.dob.setText(c.getDob());
        holder.email.setText(c.getEmail());
        holder.avatar.setImageResource(c.getAvatarResId());
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView name, dob, email;
        ImageView avatar;


        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            name = itemView.findViewById(R.id.rowName);
            dob = itemView.findViewById(R.id.rowDob);
            email = itemView.findViewById(R.id.rowEmail);
            avatar = itemView.findViewById(R.id.rowAvatar);
        }
    }

    public void updateList(List<Contact> newList) {
        this.list = newList;
        notifyDataSetChanged();
    }
}