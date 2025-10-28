package com.example.labweek8;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.content.ContentValues;
import android.database.Cursor;

import java.util.ArrayList;
import java.util.List;

public class DBHelper extends SQLiteOpenHelper {

    public static final String DB_NAME = "library.db";
    public static final int DB_VERSION = 1;

    public static final String TABLE_BOOKS = "books";
    public static final String COL_ID = "id";
    public static final String COL_TITLE = "title";
    public static final String COL_AUTHOR = "author";
    public static final String COL_GENRE = "genre";
    public static final String COL_YEAR = "year";

    public DBHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + TABLE_BOOKS + " (" +
                COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_TITLE + " TEXT, " +
                COL_AUTHOR + " TEXT, " +
                COL_GENRE + " TEXT, " +
                COL_YEAR + " INTEGER)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_BOOKS);
        onCreate(db);
    }

    // CRUD
    public long insertBook(Book b) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(COL_TITLE, b.title);
        cv.put(COL_AUTHOR, b.author);
        cv.put(COL_GENRE, b.genre);
        cv.put(COL_YEAR, b.year);
        return db.insert(TABLE_BOOKS, null, cv);
    }

    public int updateBook(Book b) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(COL_TITLE, b.title);
        cv.put(COL_AUTHOR, b.author);
        cv.put(COL_GENRE, b.genre);
        cv.put(COL_YEAR, b.year);
        return db.update(TABLE_BOOKS, cv, COL_ID + "=?",
                new String[]{String.valueOf(b.id)});
    }

    public int deleteBook(long id) {
        SQLiteDatabase db = getWritableDatabase();
        return db.delete(TABLE_BOOKS, COL_ID + "=?", new String[]{String.valueOf(id)});
    }

    public Book getBook(long id) {
        SQLiteDatabase db = getReadableDatabase();
        Cursor c = db.query(TABLE_BOOKS, null, COL_ID + "=?",
                new String[]{String.valueOf(id)}, null, null, null);
        Book b = null;
        if (c != null) {
            if (c.moveToFirst()) b = cursorToBook(c);
            c.close();
        }
        return b;
    }

    public List<Book> getAllBooks() {
        List<Book> list = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        Cursor c = db.query(TABLE_BOOKS, null, null, null, null, null, COL_TITLE + " ASC");
        if (c != null) {
            while (c.moveToNext()) list.add(cursorToBook(c));
            c.close();
        }
        return list;
    }

    private Book cursorToBook(Cursor c) {
        Book b = new Book();
        b.id = c.getLong(c.getColumnIndexOrThrow(COL_ID));
        b.title = c.getString(c.getColumnIndexOrThrow(COL_TITLE));
        b.author = c.getString(c.getColumnIndexOrThrow(COL_AUTHOR));
        b.genre = c.getString(c.getColumnIndexOrThrow(COL_GENRE));
        b.year = c.getInt(c.getColumnIndexOrThrow(COL_YEAR));
        return b;
    }
}

