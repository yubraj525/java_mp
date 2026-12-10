package com.example.fragmentexample;

import android.os.Bundle;
import android.widget.Button;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;

public class fragment_class extends AppCompatActivity {
    Button btnRect, btnSqr;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.fragment_layout);
        btnRect = findViewById(R.id.btnrect);
        btnSqr = findViewById(R.id.btnsqr);
        btnRect.setOnClickListener(v -> {
            loadFragment(new rectangle_fragment());
        });
        btnSqr.setOnClickListener(v -> {
        });

    }
void loadFragment(fragment){
    FragmentManager manager =getSupportFragmentManager();
    FragmentManager trans =manager.beginTransaction();
    trans.replace(R.id.)
}

}
