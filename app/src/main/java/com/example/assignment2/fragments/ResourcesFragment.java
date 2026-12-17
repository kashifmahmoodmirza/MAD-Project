package com.example.assignment2.fragments;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.assignment2.R;
import com.example.assignment2.adapters.ResourceAdapter;
import com.example.assignment2.data.LearningResource;

import java.util.ArrayList;
import java.util.List;

/**
 * Resources tab: loads data from an external file (assets/resources.json),
 * parses the JSON and displays it in a GridView with a custom BaseAdapter.
 */
public class ResourcesFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_resources, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        List<LearningResource> items;
        try {
            items = LearningResource.loadFromAssets(requireContext());
        } catch (Exception e) {
            items = new ArrayList<>();
            Toast.makeText(requireContext(), R.string.resources_error, Toast.LENGTH_SHORT).show();
        }

        GridView grid = view.findViewById(R.id.gvResources);
        ResourceAdapter adapter = new ResourceAdapter(requireContext(), items);
        grid.setAdapter(adapter);

        grid.setOnItemClickListener((parent, v, position, id) -> {
            LearningResource r = adapter.getItem(position);
            try {
                startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(r.getUrl())));
            } catch (Exception e) {
                Toast.makeText(requireContext(), r.getUrl(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}
