package com.example.assignment2.adapters;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import com.example.assignment2.fragments.CoursesFragment;
import com.example.assignment2.fragments.NotesFragment;
import com.example.assignment2.fragments.ResourcesFragment;

/**
 * Supplies the three tab sections to the ViewPager2 on the Dashboard.
 */
public class DashboardPagerAdapter extends FragmentStateAdapter {

    public static final int TAB_NOTES = 0;
    public static final int TAB_COURSES = 1;
    public static final int TAB_RESOURCES = 2;
    private static final int TAB_COUNT = 3;

    public DashboardPagerAdapter(@NonNull FragmentActivity activity) {
        super(activity);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        switch (position) {
            case TAB_COURSES:
                return new CoursesFragment();
            case TAB_RESOURCES:
                return new ResourcesFragment();
            case TAB_NOTES:
            default:
                return new NotesFragment();
        }
    }

    @Override
    public int getItemCount() {
        return TAB_COUNT;
    }
}
