package com.example.assignment2.data;

/**
 * Model class representing one row of the "notes" SQLite table.
 */
public class Note {

    private long id;
    private String title;
    private String content;
    private boolean important;
    private long createdAt;

    public Note(long id, String title, String content, boolean important, long createdAt) {
        this.id = id;
        this.title = title;
        this.content = content;
        this.important = important;
        this.createdAt = createdAt;
    }

    public long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getContent() {
        return content;
    }

    public boolean isImportant() {
        return important;
    }

    public long getCreatedAt() {
        return createdAt;
    }
}
