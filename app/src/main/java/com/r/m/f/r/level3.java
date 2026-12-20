package com.r.m.f.r;

import android.os.Bundle;
import com.r.m.f.r.databinding.Level3Binding;

public class level3 extends BaseActivity {

    private Level3Binding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = Level3Binding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setupToolbar("واحد های اندازه گیری");
    }
}