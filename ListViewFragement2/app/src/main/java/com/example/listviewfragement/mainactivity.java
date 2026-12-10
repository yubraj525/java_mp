    package com.example.listviewfragement;

    import android.app.Activity;
    import android.os.Bundle;
    import android.widget.Button;
    import android.widget.Toast;

    import androidx.annotation.Nullable;
    import androidx.appcompat.app.AppCompatActivity;
    import androidx.fragment.app.Fragment;
    import androidx.fragment.app.FragmentManager;

    import java.util.ArrayList;

    public  class mainactivity extends AppCompatActivity implements fragment_add_list.contractFunciton {
        Button addListbtn,showListbtn;
        ArrayList<String> items = new ArrayList<>();

        @Override
        protected void onCreate(@Nullable Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            setContentView(R.layout.main);
            addListbtn=findViewById(R.id.addlist);
            showListbtn=findViewById(R.id.showList);
            addListbtn.setOnClickListener(V->{
                showfragment(new fragment_add_list());

            });
            showListbtn.setOnClickListener(V->{
            showfragment(new listview());
            });




        }
        @Override
        public void AddItem(String item){
            items.add(item);
            Toast.makeText(this,"Item added",Toast.LENGTH_SHORT).show();

        }

        public void showfragment(Fragment fragment){
            FragmentManager fm=getSupportFragmentManager();
            fm.beginTransaction().replace(R.id.fragmentContainer,fragment).commit();
        }

    }
