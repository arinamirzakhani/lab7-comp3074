package com.example.labweek8;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ListView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private DBHelper db;
    private BookAdapter adapter;
    private ListView listView;
    private FloatingActionButton fabAdd;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        db = new DBHelper(this);
        listView = findViewById(R.id.listBooks);
        fabAdd   = findViewById(R.id.fabAdd);

        adapter = new BookAdapter(
                this,
                new ArrayList<>(),
                this::confirmDelete,
                this::openEdit // <-- handle explicit edit button
        );
        listView.setAdapter(adapter);

        // Proper empty state
        listView.setEmptyView(findViewById(R.id.emptyView));

        // ADD new
        fabAdd.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, AddEditBookActivity.class)));

        // Also allow tap-the-row to edit (kept as a bonus)
        listView.setOnItemClickListener((parent, view, position, id) -> {
            Book b = adapter.getItem(position);
            openEdit(b);
        });
    }

    private void openEdit(Book b) {
        Intent i = new Intent(MainActivity.this, AddEditBookActivity.class);
        i.putExtra("BOOK_ID", b.id);
        startActivity(i);
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadBooks();
    }

    private void loadBooks() {
        adapter.setData(db.getAllBooks());
    }

    private void confirmDelete(Book b) {
        new AlertDialog.Builder(this)
                .setTitle(R.string.confirm_delete_title)
                .setMessage(getString(R.string.confirm_delete_msg, b.title))
                .setPositiveButton(R.string.delete, (d, w) -> {
                    db.deleteBook(b.id);
                    loadBooks();
                })
                .setNegativeButton(android.R.string.cancel, null)
                .show();
    }
}
