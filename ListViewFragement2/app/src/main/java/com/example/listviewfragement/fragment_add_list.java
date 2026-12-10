package com.example.listviewfragement;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class fragment_add_list extends Fragment {
    public interface contractFunciton{
       void  AddItem(String item);
    }
    private contractFunciton listener;

    Button AddListbtn;
    EditText editaddlist;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
       if(context instanceof mainactivity){ listener = (contractFunciton) context;
    } else {
        throw new RuntimeException(context + " must implement contractFunciton");
    }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view= inflater.inflate(R.layout.fragment_add_list,container,false);
        AddListbtn=view.findViewById(R.id.AddListBtn);
        editaddlist=view.findViewById(R.id.editAddList);
        AddListbtn.setOnClickListener(v->{
            String item=editaddlist.getText().toString().trim();
            if(item.isEmpty()){
                Toast.makeText(getContext(),"Item cannot be empty",Toast.LENGTH_SHORT).show();
                return;

            }
            listener.AddItem(item);
        });


        return view;
    }
    @Override
    public void onDetach() {
        super.onDetach();
        listener = null;
    }
}
