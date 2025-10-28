package com.example.labweek8;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class AddEditBookActivity extends AppCompatActivity {

    private EditText etTitle, etAuthor, etGenre, etYear;
    private Button btnSave;
    private DBHelper db;
    private long editingId = 0; // 0 = add mode

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_edit_book);

        db = new DBHelper(this);

        etTitle  = findViewById(R.id.etTitle);
        etAuthor = findViewById(R.id.etAuthor);
        etGenre  = findViewById(R.id.etGenre);
        etYear   = findViewById(R.id.etYear);
        btnSave  = findViewById(R.id.btnSave);

        if (getIntent() != null && getIntent().hasExtra("BOOK_ID")) {
            editingId = getIntent().getLongExtra("BOOK_ID", 0);
            if (editingId > 0) {
                Book b = db.getBook(editingId);
                if (b != null) {
                    etTitle.setText(b.title);
                    etAuthor.setText(b.author);
                    etGenre.setText(b.genre);
                    etYear.setText(String.valueOf(b.year));
                    setTitle("Edit Book");
                }
            }
        } else setTitle("Add Book");

        btnSave.setOnClickListener(v -> save());
    }

    private void save() {
        String title  = etTitle.getText().toString().trim();
        String author = etAuthor.getText().toString().trim();
        String genre  = etGenre.getText().toString().trim();
        String yearStr= etYear.getText().toString().trim();

        if (TextUtils.isEmpty(title) || TextUtils.isEmpty(author) ||
                TextUtils.isEmpty(genre) || TextUtils.isEmpty(yearStr)) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        int year;
        try { year = Integer.parseInt(yearStr); }
        catch (NumberFormatException e) {
            Toast.makeText(this, "Year must be a number", Toast.LENGTH_SHORT).show();
            return;
        }

        if (editingId == 0) {
            db.insertBook(new Book(title, author, genre, year));
            Toast.makeText(this, "Book added", Toast.LENGTH_SHORT).show();
        } else {
            db.updateBook(new Book(editingId, title, author, genre, year));
            Toast.makeText(this, "Book updated", Toast.LENGTH_SHORT).show();
        }
        finish(); // MainActivity.onResume() will refresh the list
    }
}

