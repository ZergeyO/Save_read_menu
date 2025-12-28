package com.example.save_and_read;

import android.content.Context;
import android.util.Log;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.ArrayList;

public class FileManager {
    private static final String LOG_TAG = "FILE_MANAGER";
    private static final String FILE_NAME = "my_list.txt";
    private Context context;

    public FileManager(Context context) {
        this.context = context;
    }
    public boolean saveToFile(ArrayList<String> list) {
        try {
            FileOutputStream fos = context.openFileOutput(FILE_NAME, Context.MODE_PRIVATE);

            for (String item : list) {
                fos.write((item + "\n").getBytes());
            }

            fos.close();
            return true;
        } catch (IOException e) {
            Log.e(LOG_TAG, "Ошибка сохранения файла: " + e.getMessage());;
            return false;
        }
    }

    public ArrayList<String> loadFromFile() {
        ArrayList<String> list = new ArrayList<>();

        try {
            FileInputStream fis = context.openFileInput(FILE_NAME);
            InputStreamReader isr = new InputStreamReader(fis);
            BufferedReader br = new BufferedReader(isr);

            String line;
            while ((line = br.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    list.add(line);
                }
            }

            br.close();
            isr.close();
            fis.close();

            return list;
        } catch (IOException e) {
            Log.e(LOG_TAG, "Ошибка загрузки " + e.getMessage());
            return null;
        }
    }
}