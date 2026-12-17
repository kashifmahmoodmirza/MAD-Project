package com.example.assignment2.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.text.format.DateFormat;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.assignment2.R;
import com.example.assignment2.adapters.NoteAdapter;
import com.example.assignment2.data.DatabaseHelper;
import com.example.assignment2.data.Note;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;

import java.util.List;

/**
 * Notes tab: displays notes from the SQLite database in a RecyclerView
 * using the custom {@link NoteAdapter}. Supports add, edit, delete,
 * sort and mark-as-important.
 */
public class NotesFragment extends Fragment implements NoteAdapter.OnNoteActionListener {

    private DatabaseHelper db;
    private NoteAdapter adapter;
    private TextView tvEmpty;
    private int sortOrder = DatabaseHelper.SORT_NEWEST;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_notes, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        db = DatabaseHelper.getInstance(requireContext());

        RecyclerView rv = view.findViewById(R.id.rvNotes);
        tvEmpty = view.findViewById(R.id.tvEmptyNotes);
        adapter = new NoteAdapter(this);
        rv.setLayoutManager(new LinearLayoutManager(requireContext()));
        rv.setAdapter(adapter);

        view.findViewById(R.id.fabAddNote).setOnClickListener(v -> showNoteDialog(null, null));

        loadNotes();
    }

    /** Reads all notes from SQLite and pushes them to the adapter. */
    public void loadNotes() {
        if (adapter == null) return;
        List<Note> notes = db.getAllNotes(sortOrder);
        adapter.submitList(notes);
        tvEmpty.setVisibility(notes.isEmpty() ? View.VISIBLE : View.GONE);
    }

    public void setSortOrder(int sortOrder) {
        this.sortOrder = sortOrder;
        loadNotes();
    }

    public void confirmDeleteAll() {
        new MaterialAlertDialogBuilder(requireContext())
                .setTitle(R.string.action_clear_notes)
                .setMessage(R.string.confirm_delete_all)
                .setPositiveButton(R.string.action_delete, (d, w) -> {
                    db.deleteAllNotes();
                    loadNotes();
                    Toast.makeText(requireContext(), R.string.notes_cleared, Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton(R.string.action_cancel, null)
                .show();
    }

    /**
     * Shows the add/edit dialog. If {@code existing} is null a new note is created.
     * {@code prefillTitle} optionally pre-fills the title for new notes.
     */
    public void showNoteDialog(@Nullable Note existing, @Nullable String prefillTitle) {
        View dialogView = LayoutInflater.from(requireContext()).inflate(R.layout.dialog_note, null, false);
        EditText etTitle = dialogView.findViewById(R.id.etNoteTitle);
        EditText etContent = dialogView.findViewById(R.id.etNoteContent);

        if (existing != null) {
            etTitle.setText(existing.getTitle());
            etContent.setText(existing.getContent());
        } else if (prefillTitle != null) {
            etTitle.setText(prefillTitle);
        }

        AlertDialog dialog = new MaterialAlertDialogBuilder(requireContext())
                .setTitle(existing == null ? R.string.dialog_add_note : R.string.dialog_edit_note)
                .setView(dialogView)
                .setPositiveButton(R.string.action_save, null)
                .setNegativeButton(R.string.action_cancel, null)
                .create();

        // Override the positive button so the dialog stays open on validation errors
        dialog.setOnShowListener(d -> dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(v -> {
            String title = etTitle.getText().toString().trim();
            String content = etContent.getText().toString().trim();
            if (TextUtils.isEmpty(title)) {
                etTitle.setError(getString(R.string.err_empty));
                return;
            }
            if (existing == null) {
                db.addNote(title, content);
            } else {
                db.updateNote(existing.getId(), title, content);
            }
            loadNotes();
            Toast.makeText(requireContext(), R.string.note_saved, Toast.LENGTH_SHORT).show();
            dialog.dismiss();
        }));
        dialog.show();
    }

    private void confirmDelete(Note note) {
        new MaterialAlertDialogBuilder(requireContext())
                .setTitle(note.getTitle())
                .setMessage(R.string.confirm_delete_note)
                .setPositiveButton(R.string.action_delete, (d, w) -> {
                    db.deleteNote(note.getId());
                    loadNotes();
                    Toast.makeText(requireContext(), R.string.note_deleted, Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton(R.string.action_cancel, null)
                .show();
    }

    private void showDetails(Note note) {
        String created = DateFormat.format("dd MMM yyyy, hh:mm a", note.getCreatedAt()).toString();
        new MaterialAlertDialogBuilder(requireContext())
                .setTitle(note.getTitle())
                .setMessage(note.getContent() + "\n\nCreated: " + created
                        + "\nImportant: " + (note.isImportant() ? "Yes" : "No")
                        + "\nDatabase ID: " + note.getId())
                .setPositiveButton(android.R.string.ok, null)
                .show();
    }

    // ---- Item click ----
    @Override
    public void onNoteClick(Note note) {
        showDetails(note);
    }

    // ---- Popup menu (⋮ button) ----
    @Override
    public boolean onPopupAction(Note note, int menuItemId) {
        if (menuItemId == R.id.popup_important) {
            db.setImportant(note.getId(), !note.isImportant());
            loadNotes();
            return true;
        } else if (menuItemId == R.id.popup_share) {
            Intent share = new Intent(Intent.ACTION_SEND);
            share.setType("text/plain");
            share.putExtra(Intent.EXTRA_SUBJECT, note.getTitle());
            share.putExtra(Intent.EXTRA_TEXT, note.getTitle() + "\n" + note.getContent());
            startActivity(Intent.createChooser(share, getString(R.string.popup_share)));
            return true;
        } else if (menuItemId == R.id.popup_details) {
            showDetails(note);
            return true;
        }
        return false;
    }

    // ---- Context menu (long-press) ----
    @Override
    public boolean onContextItemSelected(@NonNull MenuItem item) {
        Note note = adapter != null ? adapter.getContextNote() : null;
        if (note == null) return super.onContextItemSelected(item);

        int id = item.getItemId();
        if (id == R.id.ctx_edit_note) {
            showNoteDialog(note, null);
            return true;
        } else if (id == R.id.ctx_delete_note) {
            confirmDelete(note);
            return true;
        }
        return super.onContextItemSelected(item);
    }
}
