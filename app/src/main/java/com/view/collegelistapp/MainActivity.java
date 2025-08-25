package com.view.collegelistapp;


import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    List<College> collegeList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        collegeList = new ArrayList<>();
        collegeList.add(new College("IIT Bombay", "Mumbai", R.drawable.iitbombay, "Top Engineering Institute"));
        collegeList.add(new College("IIM Ahmedabad", "Ahmedabad", R.drawable.iimahmedabad, "Top Management Institute"));
        collegeList.add(new College("AIIMS Delhi", "Delhi", R.drawable.aiimsdelhi, "Top Medical Institute"));

        CollegeAdapter adapter;
        adapter = new CollegeAdapter(collegeList);
        recyclerView.setAdapter(adapter);


        adapter = new CollegeAdapter(collegeList);
        recyclerView.setAdapter(adapter);
    }
}
