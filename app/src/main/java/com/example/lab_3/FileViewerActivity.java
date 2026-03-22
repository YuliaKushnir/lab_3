package com.example.lab_3;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.io.FileInputStream;
import java.io.IOException;

public class FileViewerActivity extends AppCompatActivity {

    private static final String FILE_NAME = "pizza_order.txt";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_file_viewer);

        TextView textView = findViewById(R.id.textFileContent);

        try (FileInputStream fis = openFileInput(FILE_NAME)) {
            byte[] bytes = new byte[fis.available()];
            fis.read(bytes);
            String text = new String(bytes);
            textView.setText(text);
        } catch (IOException e) {
            textView.setText("Файл порожній або відсутній");
        }
    }
}