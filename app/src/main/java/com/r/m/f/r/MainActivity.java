package com.r.m.f.r;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast;

import androidx.activity.OnBackPressedCallback;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;
import androidx.recyclerview.widget.GridLayoutManager;

import com.r.m.f.r.core.settings.LegacySettingsApplier;
import com.r.m.f.r.databinding.MainBinding;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private MainBinding binding;
    private List<Category> categories;
    private CategoryAdapter adapter;
    private float appliedFontScaleFactor = 1.0f;

    @Override
    protected void attachBaseContext(Context newBase) {
        appliedFontScaleFactor = LegacySettingsApplier.currentFontScaleFactor(newBase);
        super.attachBaseContext(LegacySettingsApplier.wrapBaseContext(newBase));
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        LegacySettingsApplier.applyThemeModeIfNeeded(this);
        super.onCreate(savedInstanceState);
        binding = MainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setSupportActionBar(binding.toolbar);

        setupCategories();
        setupRecyclerView();
        
        binding.fabInfo.setOnClickListener(v -> showAboutDialog());

        handleOnBackPressed();
    }

    @Override
    protected void onResume() {
        super.onResume();
        float latestFactor = LegacySettingsApplier.currentFontScaleFactor(this);
        if (Math.abs(latestFactor - appliedFontScaleFactor) > 0.001f) {
            recreate();
        }
    }

    private void setupCategories() {
        categories = new ArrayList<>();
        int rose = androidx.core.content.ContextCompat.getColor(this, R.color.badge_rose_fg);
        int plum = androidx.core.content.ContextCompat.getColor(this, R.color.badge_plum_fg);
        int coral = androidx.core.content.ContextCompat.getColor(this, R.color.badge_coral_fg);
        int amber = androidx.core.content.ContextCompat.getColor(this, R.color.badge_amber_fg);
        int teal = androidx.core.content.ContextCompat.getColor(this, R.color.badge_teal_fg);
        categories.add(new Category("فرمول انواع شکل", R.drawable.ic_launcher_foreground, rose, level1.class));
        categories.add(new Category("قانون بخش پذیری", R.drawable.ic_launcher_foreground, plum, level2.class));
        categories.add(new Category("واحد های اندازه گیری", R.drawable.ic_launcher_foreground, amber, level3.class));
        categories.add(new Category("قدرمطلق", R.drawable.ic_launcher_foreground, coral, level4.class));
        categories.add(new Category("اعداد مرکب", R.drawable.ic_launcher_foreground, teal, level5.class));
        categories.add(new Category("اعداد اول", R.drawable.ic_launcher_foreground, rose, level6.class));
        categories.add(new Category("شمارنده", R.drawable.ic_launcher_foreground, plum, level7.class));
        categories.add(new Category("ب.م.م و ک.م.م", R.drawable.ic_launcher_foreground, teal, level8.class));
        categories.add(new Category("گسترده نویس", R.drawable.ic_launcher_foreground, amber, level9.class));
        categories.add(new Category("اول یا مرکب", R.drawable.ic_launcher_foreground, coral, level10.class));
        categories.add(new Category("مشخصات اشکال", R.drawable.ic_launcher_foreground, plum, level11.class));
        categories.add(new Category("تجزیه اعداد", R.drawable.ic_launcher_foreground, teal, level12.class));
        categories.add(new Category("بزرگ و کوچک", R.drawable.ic_launcher_foreground, amber, level13.class));
        categories.add(new Category("اول یا مرکب (بازی)", R.drawable.ic_launcher_foreground, rose, level14.class));
        categories.add(new Category("نماد علمی", R.drawable.ic_launcher_foreground, plum, level15.class));
        categories.add(new Category("محاسبه گر جبری", R.drawable.ic_launcher_foreground, coral, level16.class));
    }

    private void setupRecyclerView() {
        adapter = new CategoryAdapter(this, categories);
        binding.recyclerView.setLayoutManager(new GridLayoutManager(this, 2));
        binding.recyclerView.setAdapter(adapter);
    }

    private void showAboutDialog() {
        new AlertDialog.Builder(this)
                .setTitle(R.string.about_title)
                .setMessage(R.string.about_message)
                .setPositiveButton(R.string.ok, null)
                .show();
    }

    private void handleOnBackPressed() {
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                showExitDialog();
            }
        });
    }

    private void showExitDialog() {
        new AlertDialog.Builder(this)
                .setTitle(R.string.exit_title)
                .setMessage(R.string.exit_message)
                .setPositiveButton(R.string.yes, (dialog, id) -> finish())
                .setNegativeButton(R.string.no, null)
                .show();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        
        MenuItem searchItem = menu.findItem(R.id.action_search);
        SearchView searchView = (SearchView) searchItem.getActionView();
        if (searchView != null) {
            searchView.setQueryHint(getString(R.string.search_hint));
            searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
                @Override
                public boolean onQueryTextSubmit(String query) {
                    return false;
                }

                @Override
                public boolean onQueryTextChange(String newText) {
                    adapter.filter(newText);
                    return true;
                }
            });
        }
        
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == R.id.mma) {
            showAboutDialog();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}