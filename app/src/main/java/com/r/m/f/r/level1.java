package com.r.m.f.r;

import android.os.Bundle;
import com.r.m.f.r.databinding.Level1Binding;

public class level1 extends BaseActivity {
    
    private Level1Binding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = Level1Binding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        
        setupToolbar("فرمول انواع شکل");
    }
}