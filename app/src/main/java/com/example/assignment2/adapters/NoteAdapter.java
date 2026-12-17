package com.example.assignment2.adapters;

import android.text.format.DateUtils;
import android.view.LayoutInflater;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.PopupMenu;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.assignment2.R;
import com.example.assignment2.data.Note;

import java.util.ArrayList;
import java.util.List;

/**
 * Custom RecyclerView adapter for notes stored in SQLite.
 * - Click on an item        -> listener.onNoteClick
 * - Long-press on an item   -> Context menu (Edit / Delete)
 * - Tap the ⋮ (more) button -> Popup menu (Important / Share / Details)
 */
public class NoteAdapter extends RecyclerView.Adapter<NoteAdapter.NoteViewHolder> {

    public interface OnNoteActionListener {
        void onNoteClick(Note note);

        boolean onPopupAction(Note note, int menuItemId);
    }

    private final List<Note> notes = new ArrayList<>();
    private final OnNoteActionListener listener;

    /** Note whose context menu is currently open (set on long-press). */
    private Note contextNote;

    public NoteAdapter(OnNoteActionListener listener) {
        this.listener = listener;
    }

    public void submitList(List<Note> newNotes) {
        notes.clear();
        notes.addAll(newNotes);
        notifyDataSetChanged();
    }

    public Note getContextNote() {
        return contextNote;
    }

    @NonNull
    @Override
    public NoteViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_note, parent, false);
        return new NoteViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull NoteViewHolder holder, int position) {
        Note note = notes.get(position);
        holder.tvTitle.setText(note.getTitle());
        holder.tvContent.setText(note.getContent());
        holder.tvDate.setText(DateUtils.getRelativeTimeSpanString(note.getCreatedAt()));
        holder.ivStar.setVisibility(note.isImportant() ? View.VISIBLE : View.GONE);

        holder.itemView.setOnClickListener(v -> listener.onNoteClick(note));

        // Context menu (long-press) for item-specific actions
        holder.itemView.setOnCreateContextMenuListener((menu, v, menuInfo) -> {
            contextNote = note;
            new MenuInflater(v.getContext()).inflate(R.menu.menu_note_context, menu);
            menu.setHeaderTitle(note.getTitle());
        });

        // Popup menu anchored to the "more" button
        holder.btnMore.setOnClickListener(v -> {
            PopupMenu popup = new PopupMenu(v.getContext(), v);
            popup.getMenuInflater().inflate(R.menu.menu_note_popup, popup.getMenu());
            popup.getMenu().findItem(R.id.popup_important)
                    .setTitle(note.isImportant() ? R.string.popup_unmark_important : R.string.popup_mark_important);
            popup.setOnMenuItemClickListener(item -> listener.onPopupAction(note, item.getItemId()));
            popup.show();
        });
    }

    @Override
    public int getItemCount() {
        return notes.size();
    }

    static class NoteViewHolder extends RecyclerView.ViewHolder {
        final TextView tvTitle, tvContent, tvDate;
        final ImageView ivStar;
        final ImageButton btnMore;

        NoteViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tvNoteTitle);
            tvContent = itemView.findViewById(R.id.tvNoteContent);
            tvDate = itemView.findViewById(R.id.tvNoteDate);
            ivStar = itemView.findViewById(R.id.ivImportant);
            btnMore = itemView.findViewById(R.id.btnMore);
        }
    }
}
