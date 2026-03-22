package com.example.lab_3;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class MainActivity extends AppCompatActivity
        implements InputFragment.OnInputListener, ResultFragment.OnCancelListener {

    private static final String FILE_NAME = "pizza_order.txt";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.main, new InputFragment())
                .commit();
    }

    @Override
    public void onSendResult(String text) {
        saveToFile(text);

        ResultFragment fragment = ResultFragment.newInstance(text);

        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.main, fragment)
                .commit();
    }

    @Override
    public void onCancel() {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.main, new InputFragment())
                .commit();
    }

    /** Метод для збереження даних у внутрішній пам'яті */
    public void saveToFile(String text) {
        if (text == null || text.isEmpty()) {
            Toast.makeText(this, "Немає тексту для збереження", Toast.LENGTH_SHORT).show();
            return;
        }
        try (FileOutputStream fos = openFileOutput(FILE_NAME, MODE_PRIVATE)) {
            fos.write(text.getBytes());
            Toast.makeText(this, "Файл збережено у внутрішнє сховище", Toast.LENGTH_SHORT).show();
        } catch (IOException ex) {
            Toast.makeText(this, "Помилка при збереженні: " + ex.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    public String readFromFile() {
        try (FileInputStream fis = openFileInput(FILE_NAME)) {
            byte[] bytes = new byte[fis.available()];
            fis.read(bytes);
            return new String(bytes, "UTF-8");
        } catch (IOException e) {
            return "";
        }
    }

}