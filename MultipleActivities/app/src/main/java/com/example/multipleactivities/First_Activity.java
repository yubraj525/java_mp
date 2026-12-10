package com.example.multipleactivities;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;

import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;


import androidx.annotation.Nullable;

public class First_Activity extends Activity {
@Override
protected void onCreate(@Nullable Bundle savedInstance) {
super.onCreate(savedInstance);
setContentView(R.layout.first_activity);

    EditText username=findViewById(R.id.nameValue);
    Button navigateToSecond=findViewById(R.id.navigateToSecond);
    EditText  password =findViewById(R.id.passwordValue);
    navigateToSecond.setOnClickListener(view->{
        Intent i=new Intent(First_Activity.this,second_acivity.class);
        i.putExtra("userName",username.getText().toString());

        i.putExtra("password",password.getText().toString());

        startActivityForResult(i,101);

    });


    Log.d( "onCreate:"," Activity visible");

}

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        TextView resultSecond=findViewById(R.id.resultSecondAct);


        if(requestCode==101){
            String msg=getStringExtra("msg");
            resultSecond.setText(msg);


        }
    }

    @Override
    protected void onStart() {
        super.onStart();

        Log.d( "onStart: ","Activity visible");
    }

    @Override
    protected void onResume() {
        super.onResume();

        Log.d( "onResume:"," Activity interactive");
    }

    @Override
    protected void onPause() {
        super.onPause();

        Log.d( "onPause:"," Activity losing focus");
    }

    @Override
    protected void onStop() {
        super.onStop();

        Log.d( "onStop: ","Activity no longer visible");
    }

    @Override
    protected void onRestart() {
        super.onRestart();

        Log.d( "onRestart:"," Activity restarting");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();

        Log.d( "onDestroy"," Activity destroyed");
    }
}

