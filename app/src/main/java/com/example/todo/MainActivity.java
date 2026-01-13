// MainActivity.java
package com.example.todo;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity implements TaskAdapter.OnTaskDoneListener {
    private ArrayList<String> taskList = new ArrayList<>();
    private ArrayList<String> finishedList = new ArrayList<>();
    private TaskAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        RecyclerView recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new TaskAdapter(taskList, this);
        recyclerView.setAdapter(adapter);
    }

    public void addTask(View view) {
        EditText taskInput = findViewById(R.id.taskInput);
        String task = taskInput.getText().toString();
        if (!task.isEmpty()) {
            taskList.add(task);
            adapter.notifyItemInserted(taskList.size() - 1);
            taskInput.setText("");
        } else {
            Toast.makeText(this, "Enter a task!", Toast.LENGTH_SHORT).show();
        }
    }

    public void viewFinished(View view) {
        Intent intent = new Intent(this, FinishedActivity.class);
        intent.putStringArrayListExtra("finished_tasks", finishedList);
        startActivity(intent);
    }

    @Override
    public void onTaskDone(int position) {
        String doneTask = taskList.remove(position);
        adapter.notifyItemRemoved(position);
        finishedList.add(doneTask);
    }
}
