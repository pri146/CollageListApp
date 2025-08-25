package com.view.collegelistapp;


import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class CollegeActivity extends AppCompatActivity {

    ImageView imgCollegeLogo;
    TextView tvCollegeName, tvCollegeLocation, tvCollegeDescription;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_collage);

        imgCollegeLogo = findViewById(R.id.imgCollegeLogo);
        tvCollegeName = findViewById(R.id.tvCollegeName);
        tvCollegeLocation = findViewById(R.id.tvCollegeLocation);
        tvCollegeDescription = findViewById(R.id.tvCollegeDescription);

        // Get data from intent
        Intent intent = getIntent();
        String name = intent.getStringExtra("college_name");
        String location = intent.getStringExtra("college_location");
        int logoResId = intent.getIntExtra("college_logo", R.mipmap.ic_launcher);
        String description = intent.getStringExtra("college_description");

        // Set data
        tvCollegeName.setText(name);
        tvCollegeLocation.setText(location);
        imgCollegeLogo.setImageResource(logoResId);
        tvCollegeDescription.setText(description);
    }
}
