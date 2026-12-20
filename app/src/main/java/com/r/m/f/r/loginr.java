package com.r.m.f.r;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import androidx.appcompat.app.AppCompatActivity;
import com.r.m.f.r.core.settings.LegacySettingsApplier;
import com.r.m.f.r.databinding.LoginrBinding;
import com.r.m.f.r.feature.home.HomeActivity;

public class loginr extends AppCompatActivity {
    
    private LoginrBinding binding;

    @Override
    protected void attachBaseContext(Context newBase) {
        super.attachBaseContext(LegacySettingsApplier.wrapBaseContext(newBase));
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        LegacySettingsApplier.applyThemeModeIfNeeded(this);
        super.onCreate(savedInstanceState);
        binding = LoginrBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // انیمیشن ساده برای لوگو و متن
        Animation fadeIn = AnimationUtils.loadAnimation(this, android.R.anim.fade_in);
        fadeIn.setDuration(1500);
        binding.mainCard.startAnimation(fadeIn);
        binding.tvVersionName.setText("نسخه " + BuildConfig.VERSION_NAME);

        new Handler().postDelayed(() -> {
            startActivity(new Intent(loginr.this, HomeActivity.class));
            finish();
            // انیمیشن انتقال
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
        }, 3000);
    }
}