package com.example.mobileapp;

import android.app.Activity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.Nullable;

public class interestCalc extends Activity {

    // this following line as when android creates activity my code runs
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {

        // this is like in ts creating a varible as in ts we do


        super.onCreate(savedInstanceState);
        // this is  how my xml connects to the class
        setContentView(R.layout.interestview);
        Button calculateBtn,resetBtn;
        TextView result ;
        EditText editTime,editAmount,editRate;


        // this map a real layout in a varibale
        calculateBtn=findViewById(R.id.calculateBtn);
        resetBtn = findViewById(R.id.resetBtn);
        editTime=findViewById(R.id.editTime);
        editAmount=findViewById(R.id.editAmount);
        editRate=findViewById(R.id.editRate);
        result = findViewById(R.id.result);
        // add a event listenere in a calculate
        calculateBtn.setOnClickListener(view->{
            // this is mean to get a text from it and store in variable
            double principal=Double.parseDouble(editAmount.getText().toString());
            double rate=Double.parseDouble(editRate.getText().toString());
            double time=Double.parseDouble(editTime.getText().toString());

            double simpleInterest = (principal * rate * time)/100;
            result.setText(" simple interest :" + simpleInterest );

        });

        resetBtn.setOnClickListener(view->{
            result.setText(" ");
            editTime.setText("");
            editAmount.setText("");
            editRate.setText("");



        });



    }


}
