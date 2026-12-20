package com.r.m.f.r;

import android.os.Bundle;
import com.r.m.f.r.databinding.Level2Binding;

public class level2 extends BaseActivity {

    private Level2Binding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = Level2Binding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setupToolbar("قانون بخش پذیری");
    }
}