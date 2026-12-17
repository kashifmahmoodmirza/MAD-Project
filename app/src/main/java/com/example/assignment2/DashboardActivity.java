package com.example.assignment2;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.OnBackPressedCallback;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2;

import com.example.assignment2.adapters.DashboardPagerAdapter;
import com.example.assignment2.data.DatabaseHelper;
import com.example.assignment2.fragments.NotesFragment;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.navigation.NavigationView;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

/**
 * Main screen (Assignment 3).
 * - Navigation Drawer: access to sections and app modules (Profile, Messages, Settings, About, Logout)
 * - Tabs (TabLayout + ViewPager2): Notes / Courses / Resources
 * - Options menu: Add note, Sort, Refresh, Delete all, About, Logout
 */
public class DashboardActivity extends AppCompatActivity
        implements NavigationView.OnNavigationItemSelectedListener {

    private String userEmail;
    private DrawerLayout drawerLayout;
    private NavigationView navView;
    private ViewPager2 viewPager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        userEmail = getIntent().getStringExtra("email");
        if (userEmail == null) {
            userEmail = "kashif@test.com";
        }

        // Toolbar used as the app bar (needed for the options menu)
        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        // ---- Navigation Drawer ----
        drawerLayout = findViewById(R.id.drawerLayout);
        navView = findViewById(R.id.navView);
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(this, drawerLayout, toolbar,
                R.string.drawer_open, R.string.drawer_close);
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();
        navView.setNavigationItemSelectedListener(this);

        TextView tvHeaderEmail = navView.getHeaderView(0).findViewById(R.id.tvHeaderEmail);
        tvHeaderEmail.setText(userEmail);

        // ---- Tabs ----
        viewPager = findViewById(R.id.viewPager);
        TabLayout tabLayout = findViewById(R.id.tabLayout);
        viewPager.setAdapter(new DashboardPagerAdapter(this));
        viewPager.setOffscreenPageLimit(2);

        final int[] tabTitles = {R.string.tab_notes, R.string.tab_courses, R.string.tab_resources};
        final int[] tabIcons = {android.R.drawable.ic_menu_edit,
                android.R.drawable.ic_menu_agenda, android.R.drawable.ic_menu_gallery};
        new TabLayoutMediator(tabLayout, viewPager, (tab, position) -> {
            tab.setText(tabTitles[position]);
            tab.setIcon(tabIcons[position]);
        }).attach();

        // Keep the drawer's checked item in sync with the selected tab
        final int[] drawerIds = {R.id.nav_notes, R.id.nav_courses, R.id.nav_resources};
        viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                navView.setCheckedItem(drawerIds[position]);
            }
        });

        // Keep page content (e.g. the FAB) above the system navigation bar
        ViewCompat.setOnApplyWindowInsetsListener(viewPager, (v, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.navigationBars());
            v.setPadding(0, 0, 0, bars.bottom);
            return insets;
        });

        // Back press closes the drawer first
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
                    drawerLayout.closeDrawer(GravityCompat.START);
                } else {
                    setEnabled(false);
                    getOnBackPressedDispatcher().onBackPressed();
                }
            }
        });
    }

    // ================= Options Menu =================

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_dashboard, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.action_add_note) {
            addNoteWithTitle(null);
            return true;
        } else if (id == R.id.action_sort_newest || id == R.id.action_sort_title) {
            item.setChecked(true);
            NotesFragment notes = getNotesFragment();
            if (notes != null) {
                notes.setSortOrder(id == R.id.action_sort_title
                        ? DatabaseHelper.SORT_TITLE : DatabaseHelper.SORT_NEWEST);
            }
            viewPager.setCurrentItem(DashboardPagerAdapter.TAB_NOTES);
            return true;
        } else if (id == R.id.action_refresh) {
            NotesFragment notes = getNotesFragment();
            if (notes != null) notes.loadNotes();
            Toast.makeText(this, R.string.notes_refreshed, Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.action_clear_notes) {
            NotesFragment notes = getNotesFragment();
            if (notes != null) notes.confirmDeleteAll();
            return true;
        } else if (id == R.id.action_about) {
            showAbout();
            return true;
        } else if (id == R.id.action_logout) {
            logout();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    // ================= Navigation Drawer =================

    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        boolean checkItem = false;

        if (id == R.id.nav_notes) {
            viewPager.setCurrentItem(DashboardPagerAdapter.TAB_NOTES);
            checkItem = true;
        } else if (id == R.id.nav_courses) {
            viewPager.setCurrentItem(DashboardPagerAdapter.TAB_COURSES);
            checkItem = true;
        } else if (id == R.id.nav_resources) {
            viewPager.setCurrentItem(DashboardPagerAdapter.TAB_RESOURCES);
            checkItem = true;
        } else if (id == R.id.nav_profile) {
            Intent intent = new Intent(this, ProfileActivity.class);
            intent.putExtra("email", userEmail);
            startActivity(intent);
        } else if (id == R.id.nav_messages) {
            Toast.makeText(this, "Messages module coming soon", Toast.LENGTH_SHORT).show();
        } else if (id == R.id.nav_settings) {
            Toast.makeText(this, "Settings module coming soon", Toast.LENGTH_SHORT).show();
        } else if (id == R.id.nav_about) {
            showAbout();
        } else if (id == R.id.nav_logout) {
            logout();
        }

        drawerLayout.closeDrawer(GravityCompat.START);
        return checkItem;
    }

    // ================= Helpers =================

    /** Switches to the Notes tab and opens the add-note dialog (optionally pre-filled). */
    public void addNoteWithTitle(@Nullable String title) {
        viewPager.setCurrentItem(DashboardPagerAdapter.TAB_NOTES);
        // Post so the Notes page is attached before showing the dialog
        viewPager.post(() -> {
            NotesFragment notes = getNotesFragment();
            if (notes != null && notes.isAdded()) {
                notes.showNoteDialog(null, title);
            }
        });
    }

    /** ViewPager2's FragmentStateAdapter tags each page fragment as "f" + itemId. */
    @Nullable
    private NotesFragment getNotesFragment() {
        Fragment f = getSupportFragmentManager().findFragmentByTag("f" + DashboardPagerAdapter.TAB_NOTES);
        return f instanceof NotesFragment ? (NotesFragment) f : null;
    }

    private void showAbout() {
        new MaterialAlertDialogBuilder(this)
                .setTitle(R.string.module_about)
                .setMessage(R.string.about_message)
                .setPositiveButton(android.R.string.ok, null)
                .show();
    }

    private void logout() {
        Toast.makeText(this, "Logged out", Toast.LENGTH_SHORT).show();
        Intent intent = new Intent(this, LoginActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
        startActivity(intent);
        finish();
    }
}
