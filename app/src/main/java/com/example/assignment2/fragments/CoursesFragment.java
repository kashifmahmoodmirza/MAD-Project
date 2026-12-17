package com.example.assignment2.fragments;

import android.os.Bundle;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.assignment2.DashboardActivity;
import com.example.assignment2.R;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;

import java.util.Arrays;
import java.util.List;

/**
 * Courses tab: displays an internal string-array (res/values/strings.xml)
 * in a ListView using the default {@link ArrayAdapter}.
 * Long-press opens a context menu registered on the ListView.
 */
public class CoursesFragment extends Fragment {

    private List<String> courses;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_courses, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Internal data source: string-array resource
        courses = Arrays.asList(getResources().getStringArray(R.array.courses));

        ListView lv = view.findViewById(R.id.lvCourses);
        // Default adapter with a built-in Android row layout
        ArrayAdapter<String> adapter = new ArrayAdapter<>(requireContext(),
                android.R.layout.simple_list_item_1, courses);
        lv.setAdapter(adapter);

        lv.setOnItemClickListener((parent, v, position, id) ->
                Toast.makeText(requireContext(), courses.get(position), Toast.LENGTH_SHORT).show());

        registerForContextMenu(lv);
    }

    @Override
    public void onCreateContextMenu(@NonNull ContextMenu menu, @NonNull View v,
                                    @Nullable ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        requireActivity().getMenuInflater().inflate(R.menu.menu_course_context, menu);
        if (menuInfo instanceof AdapterView.AdapterContextMenuInfo) {
            menu.setHeaderTitle(courses.get(((AdapterView.AdapterContextMenuInfo) menuInfo).position));
        }
    }

    @Override
    public boolean onContextItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id != R.id.ctx_course_details && id != R.id.ctx_course_add_note) {
            return super.onContextItemSelected(item);
        }
        AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) item.getMenuInfo();
        if (info == null) return false;
        String course = courses.get(info.position);

        if (id == R.id.ctx_course_details) {
            new MaterialAlertDialogBuilder(requireContext())
                    .setTitle(course)
                    .setMessage("Course #" + (info.position + 1) + " of " + courses.size())
                    .setPositiveButton(android.R.string.ok, null)
                    .show();
        } else {
            // Jump to the Notes tab and open the add dialog pre-filled with the course name
            if (requireActivity() instanceof DashboardActivity) {
                ((DashboardActivity) requireActivity()).addNoteWithTitle(course);
            }
        }
        return true;
    }
}
