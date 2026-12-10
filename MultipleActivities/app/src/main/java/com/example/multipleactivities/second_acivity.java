package com.example.multipleactivities;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;

import android.widget.Button;
import android.widget.TextView;

public class second_acivity extends Activity {


        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            setContentView(R.layout.second_layout);
            TextView textview=findViewById(R.id.detail);
            Button btnToNavigateFirst=findViewById(R.id.navigateToFirst);

            btnToNavigateFirst.setOnClickListener(view->{
                Intent i2= new Intent(second_acivity.this,First_Activity.class);
                setResult(101,i2);
                finish();


            });

            textview.setText(getIntent().getStringExtra("userName"));
            Log.d("SecondActivity", "onCreate: Activity created");
        }

        @Override
        protected void onStart() {
            super.onStart();
            Log.d("SecondActivity", "onStart: Activity visible");
        }

        @Override
        protected void onResume() {
            super.onResume();
            Log.d("SecondActivity", "onResume: Activity interactive");
        }

        @Override
        protected void onPause() {
            super.onPause();
            Log.d("SecondActivity", "onPause: Activity losing focus");
        }

        @Override
        protected void onStop() {
            super.onStop();
            Log.d("SecondActivity", "onStop: Activity not visible");
        }

        @Override
        protected void onRestart() {
            super.onRestart();
            Log.d("SecondActivity", "onRestart: Activity restarting");
        }

        @Override
        protected void onDestroy() {
            super.onDestroy();
            Log.d("SecondActivity", "onDestroy: Activity destroyed");
        }
    }


