package com.r.m.f.r;

import android.os.Bundle;
import android.widget.Toast;
import com.r.m.f.r.databinding.Level12Binding;
import java.util.ArrayList;
import java.util.List;

public class level12 extends BaseActivity {

    private Level12Binding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = Level12Binding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setupToolbar("تجزیه اعداد");

        binding.tn1.setOnClickListener(v -> {
            String input = binding.ete1.getText().toString().trim();
            if (input.isEmpty()) {
                Toast.makeText(this, "لطفاً عددی وارد کنید", Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                long number = Long.parseLong(input);
                if (number < 2) {
                    Toast.makeText(this, "عدد باید حداقل ۲ باشد", Toast.LENGTH_SHORT).show();
                    return;
                }

                List<Long> factors = getPrimeFactors(number);
                
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < factors.size(); i++) {
                    sb.append(factors.get(i));
                    if (i < factors.size() - 1) {
                        sb.append(" × ");
                    }
                }
                
                binding.xt1.setText(sb.toString());

            } catch (NumberFormatException e) {
                Toast.makeText(this, "ورودی نامعتبر!", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private List<Long> getPrimeFactors(long n) {
        List<Long> factors = new ArrayList<>();
        for (long i = 2; i <= n / i; i++) {
            while (n % i == 0) {
                factors.add(i);
                n /= i;
            }
        }
        if (n > 1) {
            factors.add(n);
        }
        return factors;
    }
}