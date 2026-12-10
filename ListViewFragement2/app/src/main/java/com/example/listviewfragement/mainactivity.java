package com.example.listviewfragement;

import android.app.Activity;
import android.os.Bundle;

import androidx.annotation.Nullable;

public class mainactivity extends Activity {
    Button addListbtn,showListbtn;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.main);
        addListbtn=findViewById(R.id.addlist);
        addListbtn.setonClickListener(){

        }

    }
}
