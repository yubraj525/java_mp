package com.example.datatransfer;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.first); // Replace with your first layout file name

        EditText nameValue = findViewById(R.id.nameValue);
        EditText emailValue = findViewById(R.id.emailValue);
        RadioButton male=findViewById(R.id.radioMale);
         Spinner spinner = findViewById(R.id.spinner);
        Button buttonfirst = findViewById(R.id.buttonfirst);


        buttonfirst.setOnClickListener(v -> {
            String name = nameValue.getText().toString().trim();
            String email = emailValue.getText().toString().trim();



//            int selectedSexId = sexoption.getCheckedRadioButtonId();
//            if (selectedSexId == -1) {
//                Toast.makeText(this, "Please select an option", Toast.LENGTH_SHORT).show();
//                return;
//            }


            String sex = male.isChecked()? "male" : "female";

            String course = spinner.getSelectedItem() != null
                    ? spinner.getSelectedItem().toString()
                    : "";

            Intent intent = new Intent(MainActivity.this, SecondActivity.class);
            intent.putExtra("EXTRA_NAME", name);
            intent.putExtra("EXTRA_EMAIL", email);
            intent.putExtra("EXTRA_SEX", sex);
            intent.putExtra("EXTRA_COURSE", course);
            startActivity(intent);
        });
    }
}