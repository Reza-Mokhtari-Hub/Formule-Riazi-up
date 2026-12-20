package com.r.m.f.r;

import android.content.Context;
import android.os.Bundle;
import android.view.MenuItem;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import com.r.m.f.r.core.settings.LegacySettingsApplier;

public abstract class BaseActivity extends AppCompatActivity {

    private float appliedFontScaleFactor = 1.0f;

    @Override
    protected void attachBaseContext(Context newBase) {
        appliedFontScaleFactor = LegacySettingsApplier.currentFontScaleFactor(newBase);
        super.attachBaseContext(LegacySettingsApplier.wrapBaseContext(newBase));
    }

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        LegacySettingsApplier.applyThemeModeIfNeeded(this);
        super.onCreate(savedInstanceState);
    }

    @Override
    protected void onResume() {
        super.onResume();
        float latestFactor = LegacySettingsApplier.currentFontScaleFactor(this);
        if (Math.abs(latestFactor - appliedFontScaleFactor) > 0.001f) {
            recreate();
        }
    }

    protected void setupToolbar(String title) {
        Toolbar toolbar = findViewById(R.id.toolbar);
        if (toolbar != null) {
            setSupportActionBar(toolbar);
            if (getSupportActionBar() != null) {
                getSupportActionBar().setTitle(title);
                getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            }
        }
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            getOnBackPressedDispatcher().onBackPressed();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}