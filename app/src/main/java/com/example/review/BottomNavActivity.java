package com.example.review;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

import com.example.review.databinding.ActivityBottomNavBinding;

public class BottomNavActivity extends AppCompatActivity {

    private ActivityBottomNavBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Inflate view binding
        binding = ActivityBottomNavBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Load default fragment (HomeFragment)
        loadFragment(new HomeFragment());

        // Handle BottomNavigationView item clicks
        binding.bnvBottom.setOnItemSelectedListener(item -> {
            Fragment selectedFragment = null;

            int id = item.getItemId(); // get menu item ID

            if (id == R.id.home) {
                selectedFragment = new HomeFragment();
            } else if (id == R.id.calender) {
                selectedFragment = new CalenderFragment();
            } else if (id == R.id.task) {
                selectedFragment = new NoteFragment();
            } else if (id == R.id.user) {
                selectedFragment = new UserFragment();
            }
            // Ignore R.id.fab since it’s disabled

            if (selectedFragment != null) {
                loadFragment(selectedFragment);
            }

            return true;
        });

        // FloatingActionButton click
        binding.fabAdd.setOnClickListener(v -> {
            // TODO: Add action for FAB (e.g., create new task/note)
        });
    }

    // Helper method to load fragment
    private void loadFragment(Fragment fragment) {
        FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
        transaction.replace(R.id.frame_layout, fragment); // Use FrameLayout id
        transaction.commit();
    }
}
