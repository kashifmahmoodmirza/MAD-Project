package com.example.assignment2.data;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

/**
 * Internal data source: a local SQLite database that stores the user's notes.
 * Provides basic CRUD operations used by the Notes tab.
 */
public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DB_NAME = "assignment_app.db";
    private static final int DB_VERSION = 1;

    private static final String TABLE_NOTES = "notes";
    private static final String COL_ID = "id";
    private static final String COL_TITLE = "title";
    private static final String COL_CONTENT = "content";
    private static final String COL_IMPORTANT = "important";
    private static final String COL_CREATED = "created_at";

    public static final int SORT_NEWEST = 0;
    public static final int SORT_TITLE = 1;

    private static DatabaseHelper instance;

    public static synchronized DatabaseHelper getInstance(Context context) {
        if (instance == null) {
            instance = new DatabaseHelper(context.getApplicationContext());
        }
        return instance;
    }

    private DatabaseHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + TABLE_NOTES + " ("
                + COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COL_TITLE + " TEXT NOT NULL, "
                + COL_CONTENT + " TEXT, "
                + COL_IMPORTANT + " INTEGER DEFAULT 0, "
                + COL_CREATED + " INTEGER)");

        // Seed some sample data so the list is not empty on first launch
        long now = System.currentTimeMillis();
        insert(db, "Welcome", "Long-press a note for Edit/Delete, tap ⋮ for more options.", true, now);
        insert(db, "Assignment 3", "Adapters, SQLite, menus, tabs and navigation drawer.", false, now - 60_000);
        insert(db, "Shopping List", "Milk, bread, eggs, coffee.", false, now - 120_000);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NOTES);
        onCreate(db);
    }

    private static void insert(SQLiteDatabase db, String title, String content, boolean important, long created) {
        ContentValues values = new ContentValues();
        values.put(COL_TITLE, title);
        values.put(COL_CONTENT, content);
        values.put(COL_IMPORTANT, important ? 1 : 0);
        values.put(COL_CREATED, created);
        db.insert(TABLE_NOTES, null, values);
    }

    public List<Note> getAllNotes(int sortOrder) {
        String orderBy = sortOrder == SORT_TITLE
                ? COL_TITLE + " COLLATE NOCASE ASC"
                : COL_CREATED + " DESC";
        List<Note> notes = new ArrayList<>();
        try (Cursor c = getReadableDatabase().query(TABLE_NOTES, null, null, null, null, null, orderBy)) {
            while (c.moveToNext()) {
                notes.add(new Note(
                        c.getLong(c.getColumnIndexOrThrow(COL_ID)),
                        c.getString(c.getColumnIndexOrThrow(COL_TITLE)),
                        c.getString(c.getColumnIndexOrThrow(COL_CONTENT)),
                        c.getInt(c.getColumnIndexOrThrow(COL_IMPORTANT)) == 1,
                        c.getLong(c.getColumnIndexOrThrow(COL_CREATED))));
            }
        }
        return notes;
    }

    public void addNote(String title, String content) {
        insert(getWritableDatabase(), title, content, false, System.currentTimeMillis());
    }

    public void updateNote(long id, String title, String content) {
        ContentValues values = new ContentValues();
        values.put(COL_TITLE, title);
        values.put(COL_CONTENT, content);
        getWritableDatabase().update(TABLE_NOTES, values, COL_ID + "=?", new String[]{String.valueOf(id)});
    }

    public void setImportant(long id, boolean important) {
        ContentValues values = new ContentValues();
        values.put(COL_IMPORTANT, important ? 1 : 0);
        getWritableDatabase().update(TABLE_NOTES, values, COL_ID + "=?", new String[]{String.valueOf(id)});
    }

    public void deleteNote(long id) {
        getWritableDatabase().delete(TABLE_NOTES, COL_ID + "=?", new String[]{String.valueOf(id)});
    }

    public void deleteAllNotes() {
        getWritableDatabase().delete(TABLE_NOTES, null, null);
    }
}
