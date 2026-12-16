package com.example.dialoglistadapter;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class main extends AppCompatActivity {

    private Button showDialog;
    private ListView listView;
    private final ArrayList<String> list = new ArrayList<>();
    private RowActionAdapter adapter;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.main);

        showDialog = findViewById(R.id.showDialog);
        listView = findViewById(R.id.listView);

        // Inline listener: `main` lai implement garnu pardaina
        adapter = new RowActionAdapter(this, R.layout.row_list_format, list, new RowActionAdapter.OnRowActionListener() {
            @Override
            public void onEdit(int position) {
                // Jaba kunai row ko Edit thichinchha, tesko `position` yaha aauchha
                openItemDialog(position);
            }

            @Override
            public void onDelete(int position) {
                // Jaba kunai row ko Delete thichinchha, tesko `position` yaha aauchha
                list.remove(position);
                adapter.notifyDataSetChanged(); // ListView re-render garcha
                Toast.makeText(main.this, "deleted item", Toast.LENGTH_SHORT).show();
            }
        });

        listView.setAdapter(adapter);

        // New item add garna lai (-1 = add mode)
        showDialog.setOnClickListener(v -> openItemDialog(-1));
    }

    // position == -1 -> Add | position >= 0 -> Edit at `position`
    private void openItemDialog(int position) {
        View view = getLayoutInflater().inflate(R.layout.dialog_layout, null);
        Button saveBtn = view.findViewById(R.id.addItemBtn);
        EditText editText = view.findViewById(R.id.editItem);

        boolean isEditing = position >= 0;
        if (isEditing) {
            saveBtn.setText("Update");
            editText.setText(list.get(position));
            editText.setSelection(editText.getText().length());
        } else {
            saveBtn.setText("Add");
        }

        AlertDialog dialog = new AlertDialog.Builder(this)
                .setView(view)
                .setCancelable(true)
                .create();

        saveBtn.setOnClickListener(v -> {
            String value = editText.getText().toString().trim();
            if (value.isEmpty()) {
                Toast.makeText(this, "cannot be empty", Toast.LENGTH_SHORT).show();
                return;
            }

            if (isEditing) {
                list.set(position, value);
                Toast.makeText(this, "updated item", Toast.LENGTH_SHORT).show();
                dialog.dismiss();
            } else {
                list.add(value);
                editText.setText("");
                Toast.makeText(this, "added item", Toast.LENGTH_SHORT).show();
            }

            adapter.notifyDataSetChanged();
        });

        dialog.show();
    }

    private static class RowActionAdapter extends ArrayAdapter<String> {

        interface OnRowActionListener {
            void onEdit(int position);
            void onDelete(int position);
        }

        private final ArrayList<String> items;
        private final OnRowActionListener listener;

        RowActionAdapter(@NonNull Context context, int resource, @NonNull ArrayList<String> items, OnRowActionListener listener) {
            super(context, resource, items);
            this.items = items;
            this.listener = listener;
        }

        @NonNull
        @Override
        public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
            View row = convertView;
            if (row == null) {
                row = LayoutInflater.from(getContext()).inflate(R.layout.row_list_format, parent, false);
            }

            TextView listContent = row.findViewById(R.id.listContent);
            Button btnEdit = row.findViewById(R.id.btnEdit);
            Button btnDelete = row.findViewById(R.id.btnDelete);

            listContent.setText(items.get(position));

            // Hareko row ko button le aafno `position` listener ma pathaunchha
            btnEdit.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onEdit(position);
                }
            });

            btnDelete.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onDelete(position);
                }
            });

            return row;
        }
    }
}