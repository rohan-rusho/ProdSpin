package com.rsu.avisena;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;
import android.view.View;
import android.widget.Spinner;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import android.widget.Toast;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;

import java.util.HashMap;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private Spinner spinnerCategory;
    private AppCompatButton btnSpin, btnCopy, btnShare, btnReset;
    private CardView resultCardProdSpin;
    private TextView textTask;
    private String taskText = "";
    private HashMap<String, String[]> taskMap;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        spinnerCategory = findViewById(R.id.spinnerCategory);
        btnSpin = findViewById(R.id.btnSpin);
        btnCopy = findViewById(R.id.btnCopy);
        btnShare = findViewById(R.id.btnShare);
        btnReset = findViewById(R.id.btnReset);
        resultCardProdSpin = findViewById(R.id.resultCardProdSpin);
        textTask = findViewById(R.id.textTask);

        final String[] categories = {"Study", "Clean", "Focus"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, categories);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCategory.setAdapter(adapter);

        // Task pool
        taskMap = new HashMap<>();
        taskMap.put("Study", new String[]{
                "Review yesterday's notes.",
                "Solve 3 practice questions.",
                "Summarize a chapter.",
                "Read 10 pages of your textbook.",
                "Create flashcards for a new topic."
        });
        taskMap.put("Clean", new String[]{
                "Tidy up your work desk.",
                "Organize one drawer.",
                "Empty the trash bin.",
                "Wipe your computer screen.",
                "Sweep or vacuum one room."
        });
        taskMap.put("Focus", new String[]{
                "Work 15 minutes without checking your phone.",
                "List your top 3 priorities and do one now.",
                "Set a 25-minute timer and focus on one task.",
                "Write down what is distracting you.",
                "Take 5 deep breaths and start a focused session."
        });

        btnSpin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showRandomTask();
            }
        });

        btnCopy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                copyTask();
            }
        });

        btnShare.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                shareTask();
            }
        });

        btnReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetTask();
            }
        });
    }

    private void showRandomTask() {
        String category = spinnerCategory.getSelectedItem().toString();
        String[] tasks = taskMap.get(category);

        if (tasks != null && tasks.length > 0) {
            int idx = new Random().nextInt(tasks.length);
            taskText = tasks[idx];
            textTask.setText(taskText);

            resultCardProdSpin.setVisibility(View.VISIBLE);
            btnCopy.setVisibility(View.VISIBLE);
            btnShare.setVisibility(View.VISIBLE);
        } else {
            Toast.makeText(this, "No tasks available for this category.", Toast.LENGTH_SHORT).show();
        }
    }

    private void copyTask() {
        if (taskText != null && !taskText.isEmpty()) {
            ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
            ClipData clip = ClipData.newPlainText("ProdSpin Task", taskText);
            clipboard.setPrimaryClip(clip);
            Toast.makeText(this, "Task copied!", Toast.LENGTH_SHORT).show();
        }
    }

    private void shareTask() {
        if (taskText != null && !taskText.isEmpty()) {
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_TEXT, taskText);
            startActivity(Intent.createChooser(shareIntent, "Share Task"));
        }
    }

    private void resetTask() {
        taskText = "";
        resultCardProdSpin.setVisibility(View.GONE);
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
        textTask.setText("Your task will appear here.");
    }
}