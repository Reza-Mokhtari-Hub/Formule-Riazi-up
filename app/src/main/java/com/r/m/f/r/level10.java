package com.r.m.f.r;

import android.os.Bundle;
import android.widget.Toast;
import com.r.m.f.r.databinding.Level10Binding;

public class level10 extends BaseActivity {

    private Level10Binding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = Level10Binding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setupToolbar("اول یا مرکب");

        binding.b1.setOnClickListener(v -> {
            String input = binding.e1.getText().toString().trim();
            if (input.isEmpty()) {
                Toast.makeText(this, "لطفاً عددی وارد کنید", Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                int number = Integer.parseInt(input);
                if (number < 1) {
                    Toast.makeText(this, "لطفاً عدد مثبت بزرگتر از صفر وارد کنید", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (number == 1) {
                    binding.t1.setText("نه اول و نه مرکب");
                } else if (isPrime(number)) {
                    binding.t1.setText("عدد اول است");
                } else {
                    binding.t1.setText("عدد مرکب است");
                }

            } catch (NumberFormatException e) {
                Toast.makeText(this, "ورودی نامعتبر!", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private boolean isPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) return false;
        }
        return true;
    }
}