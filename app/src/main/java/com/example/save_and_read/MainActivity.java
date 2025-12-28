package com.example.save_and_read;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.PopupMenu;
import android.widget.Toast;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    private RecyclerView recyclerView;
    private ItemAdapter adapter;
    private ArrayList<String> itemList = new ArrayList<>();
    private EditText inputText;
    private FileManager fileManager;
    private Button menuButton;
    private Button addButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        fileManager = new FileManager(this);

        inputText = findViewById(R.id.inputText);
        recyclerView = findViewById(R.id.recyclerView);
        addButton = findViewById(R.id.addButton);
        menuButton = findViewById(R.id.menuButton);

        adapter = new ItemAdapter(itemList);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        addButton.setOnClickListener(v -> addItem());
        menuButton.setOnClickListener(v -> showPopupMenu(v));
    }
    private void showPopupMenu(View view) {
        PopupMenu popupMenu = new PopupMenu(this, view);
        popupMenu.getMenuInflater().inflate(R.menu.file_menu, popupMenu.getMenu());

        popupMenu.setOnMenuItemClickListener(item -> {
            int id = item.getItemId();

            if (id == R.id.menu_save) {
                saveItems();
                return true;
            } else if (id == R.id.menu_load) {
                loadItems();
                return true;
            }
            return false;
        });

        popupMenu.show();
    }

    private void addItem() {
        String text = inputText.getText().toString().trim();
        if (!text.isEmpty()) {
            itemList.add(text);
            adapter.notifyItemInserted(itemList.size() - 1);
           // inputText.setText("");
        } else {
            Toast.makeText(this, "Введите текст", Toast.LENGTH_SHORT).show();
        }
    }
    private void saveItems() {
        boolean saved = fileManager.saveToFile(itemList);
        if (saved) {
            Toast.makeText(this, "Список сохранен", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "Ошибка сохранения", Toast.LENGTH_SHORT).show();
        }
    }

    private void loadItems() {
        ArrayList<String> loadedList = fileManager.loadFromFile();
        if (loadedList != null) {
            itemList.clear();
            itemList.addAll(loadedList);
            adapter.notifyDataSetChanged();
            Toast.makeText(this, "Список загружен", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "Ошибка загрузки", Toast.LENGTH_SHORT).show();
        }
    }
}