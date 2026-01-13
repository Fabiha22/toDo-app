package com.example.todo;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class FinishedActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_finished);

        ArrayList<String> finishedTasks = getIntent().getStringArrayListExtra("finished_tasks");
        ListView listView = findViewById(R.id.finishedListView);
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, finishedTasks);
        listView.setAdapter(adapter);
    }
}
