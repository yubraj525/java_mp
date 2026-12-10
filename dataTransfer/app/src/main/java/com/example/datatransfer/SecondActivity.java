package com.example.datatransfer;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

public class SecondActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.second);

        TextView displayName = findViewById(R.id.displayName);
        TextView displayEmail = findViewById(R.id.displayEmail);
        TextView displaySex = findViewById(R.id.displaySex);
        TextView displayCourse = findViewById(R.id.displayCourse);

        Intent intent = getIntent();
        String name = intent.getStringExtra("EXTRA_NAME");
        String email = intent.getStringExtra("EXTRA_EMAIL");
        String sex = intent.getStringExtra("EXTRA_SEX");
        String course = intent.getStringExtra("EXTRA_COURSE");

        displayName.setText("Name: " + (name != null ? name : ""));
        displayEmail.setText("Email: " + (email != null ? email : ""));
        displaySex.setText("Sex: " + (sex != null ? sex : ""));
        displayCourse.setText("Course: " + (course != null ? course : ""));
    }
}