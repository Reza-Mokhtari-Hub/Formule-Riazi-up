package com.r.m.f.r;

import android.os.Bundle;
import android.widget.Toast;
import com.r.m.f.r.databinding.Level13Binding;

public class level13 extends BaseActivity {

    private Level13Binding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = Level13Binding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setupToolbar("بزرگ و کوچک");

        binding.btn15.setOnClickListener(v -> {
            String s1 = binding.num1.getText().toString().trim();
            String s2 = binding.num2.getText().toString().trim();

            if (s1.isEmpty() || s2.isEmpty()) {
                Toast.makeText(this, "لطفاً هر دو عدد را وارد کنید", Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                double a = Double.parseDouble(s1);
                double b = Double.parseDouble(s2);

                binding.tvNum1Display.setText(s1);
                binding.tvNum2Display.setText(s2);

                if (a > b) {
                    binding.alamat.setText(">");
                } else if (a < b) {
                    binding.alamat.setText("<");
                } else {
                    binding.alamat.setText("=");
                }

            } catch (NumberFormatException e) {
                Toast.makeText(this, "ورودی نامعتبر!", Toast.LENGTH_SHORT).show();
            }
        });
    }
}