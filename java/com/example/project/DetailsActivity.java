package com.example.project;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class DetailsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_details);

        TextView dName = findViewById(R.id.dName);
        TextView dType = findViewById(R.id.dType);
        TextView dInfo = findViewById(R.id.dInfo);

        dName.setText(getIntent().getStringExtra("name"));
        dType.setText(getIntent().getStringExtra("type"));
        dInfo.setText(getIntent().getStringExtra("info"));
    }
}