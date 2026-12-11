//package com.example.dialoglistadapter;
//
//import android.app.Activity;
//import android.app.Dialog;
//import android.os.Bundle;
//import android.view.View;
//import android.widget.Adapter;
//import android.widget.ArrayAdapter;
//import android.widget.Button;
//import android.widget.EditText;
//import android.widget.ListView;
//import android.widget.Toast;
//
//import androidx.annotation.Nullable;
//
//import com.google.android.material.dialog.MaterialAlertDialogBuilder;
//
//import java.lang.reflect.Array;
//import java.util.ArrayList;
//
//import kotlin.jvm.internal.markers.KMutableList;
//
//public class main extends Activity {
//    private Button showDialog;
//    private ArrayList<String> list = new ArrayList<>();
//    private ArrayAdapter<String> adapter;
//
//    @Override
//    protected void onCreate(@Nullable Bundle savedInstanceState) {
//        super.onCreate(savedInstanceState);
//         setContentView(R.layout.main);
//         showDialog=findViewById(R.id.showDialog);
//         showDialog.setOnClickListener(V->{
//
//             View view=getLayoutInflater().inflate(R.layout.dialog_layout,null);
//             ListView listView = findViewById(R.id.listView); // Replace with your ListView ID in dialog_layout.xml
//             if (listView != null) {
//                 listView.setAdapter(adapter);
//             }
//             adapter= new ArrayAdapter<>(this,R.layout.row_list_format,R.id.listContent,list);
//             var dialog= new MaterialAlertDialogBuilder(this).setView(view).setCancelable(true).create();
//             Button addItem=view.findViewById(R.id.addItemBtn);
//             EditText itemtext=view.findViewById(R.id.editItem);
//             addItem.setOnClickListener(v->{
//
//                 String item=itemtext.getText().toString();
//                 if(item.isEmpty()){
//                     Toast.makeText(this,"cannot be empty",Toast.LENGTH_LONG).show();
//                     return;
//                 }
//                 list.add(item);
//                 Toast.makeText(this,"added item ",Toast.LENGTH_LONG).show();
//                 adapter.notifyDataSetChanged();
//
//
//
//             });
//             dialog.show();
//
//
//
//         });
//
//
//    }
//}



package com.example.dialoglistadapter;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.annotation.Nullable;

import com.google.android.material.dialog.MaterialAlertDialogBuilder;

import java.util.ArrayList;

public class main extends Activity {
    private Button showDialog;
    private final ArrayList<String> list = new ArrayList<>();
    private ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.main);
        showDialog = findViewById(R.id.showDialog);

        showDialog.setOnClickListener(V -> {
            View view = getLayoutInflater().inflate(R.layout.dialog_layout, null);

            adapter = new ArrayAdapter<>(this, R.layout.row_list_format, R.id.listContent, list);

            ListView listView = findViewById(R.id.listView); // Must use view.findViewById(...)
            if (listView != null) {
                listView.setAdapter(adapter); // Must run after adapter is created
            }

            var dialog = new MaterialAlertDialogBuilder(this)
                    .setView(view)
                    .setCancelable(true)
                    .create();

            Button addItem = view.findViewById(R.id.addItemBtn);
            EditText itemtext = view.findViewById(R.id.editItem);

            addItem.setOnClickListener(v -> {
                String item = itemtext.getText().toString().trim();
                if (item.isEmpty()) {
                    Toast.makeText(this, "cannot be empty", Toast.LENGTH_LONG).show();
                    return;
                }

                list.add(item);
                itemtext.setText("");
                Toast.makeText(this, "added item ", Toast.LENGTH_LONG).show();
                adapter.notifyDataSetChanged();
            });

            dialog.show();
        });
    }
}