package com.example.a30_3;


import androidx.appcompat.app.AppCompatActivity;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Spinner;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    EditText editTitle, editAuthor;
    Spinner spinnerStatus;
    Button btnInsert, btnView;
    ListView listBooks;

    DBHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTitle = findViewById(R.id.editTitle);
        editAuthor = findViewById(R.id.editAuthor);
        spinnerStatus = findViewById(R.id.spinnerStatus);
        btnInsert = findViewById(R.id.btnInsert);
        btnView = findViewById(R.id.btnView);
        listBooks = findViewById(R.id.listBooks);

        db = new DBHelper(this);

        // Spinner options
        String[] states = {"Available", "Not Available"};
        ArrayAdapter<String> ad =
                new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, states);
        spinnerStatus.setAdapter(ad);

        btnInsert.setOnClickListener(v -> {
            db.insertBook(
                    editTitle.getText().toString(),
                    editAuthor.getText().toString(),
                    spinnerStatus.getSelectedItem().toString()
            );

            editTitle.setText("");
            editAuthor.setText("");
        });

        btnView.setOnClickListener(v -> loadAvailableBooks());
    }

    private void loadAvailableBooks() {
        Cursor c = db.getAvailableBooks();
        ArrayList<String> list = new ArrayList<>();

        while (c.moveToNext()) {
            String title = c.getString(1);
            String author = c.getString(2);
            list.add("Title: " + title + " | Author: " + author);
        }

        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, list);

        listBooks.setAdapter(adapter);
    }
}
