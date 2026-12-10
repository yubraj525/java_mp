package com.example.listviewfragement;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import java.util.ArrayList;

public class listview extends Fragment {
    ListView listview;
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view= inflater.inflate(R.layout.listview,container,false);
        ArrayList<String> listToShow = new ArrayList<>();
        listview=view.findViewById(R.id.listView);
        Context ctx = getContext();
        if (ctx instanceof mainactivity) {
            mainactivity main = (mainactivity) ctx;
            listToShow = main.items;
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                requireContext(),
                android.R.layout.simple_list_item_1,
                listToShow
        );
        listview.setAdapter(adapter);

        return view;
    }
}
