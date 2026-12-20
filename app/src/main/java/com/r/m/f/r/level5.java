package com.r.m.f.r;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import com.r.m.f.r.databinding.Level5Binding;
import java.util.ArrayList;
import java.util.List;

public class level5 extends BaseActivity {

    private Level5Binding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = Level5Binding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setupToolbar("اعداد مرکب");

        binding.btn3.setOnClickListener(v -> {
            try {
                String s1 = binding.et1.getText().toString();
                String s2 = binding.et2.getText().toString();

                if (s1.isEmpty() || s2.isEmpty()) {
                    Toast.makeText(this, "لطفاً بازه را مشخص کنید", Toast.LENGTH_SHORT).show();
                    return;
                }

                int a = Integer.parseInt(s1);
                int b = Integer.parseInt(s2);

                if (b < a) {
                    int t = a;
                    a = b;
                    b = t;
                }

                // محدودیت برای جلوگیری از هنگ کردن برنامه
                if (b - a > 10000) {
                    Toast.makeText(this, "بازه انتخاب شده بسیار بزرگ است", Toast.LENGTH_SHORT).show();
                    return;
                }

                binding.progressBar.setVisibility(View.VISIBLE);
                
                // انجام عملیات در یک ترد جداگانه برای جلوگیری از فریز شدن UI
                int finalA = a;
                int finalB = b;
                new Thread(() -> {
                    List<Integer> list = new ArrayList<>();
                    for (int i = finalA; i <= finalB; i++) {
                        if (!isPrime(i) && i > 1) {
                            list.add(i);
                        }
                    }
                    
                    String result = list.toString().replace("[", "").replace("]", "");
                    
                    runOnUiThread(() -> {
                        binding.progressBar.setVisibility(View.GONE);
                        if (list.isEmpty()) {
                            binding.tv1.setText("در این بازه عدد مرکبی یافت نشد");
                        } else {
                            binding.tv1.setText(result);
                        }
                    });
                }).start();

            } catch (Exception e) {
                Toast.makeText(this, "ورودی نامعتبر!", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private boolean isPrime(int number) {
        if (number < 2) return false;
        for (int i = 2; i <= Math.sqrt(number); i++) {
            if (number % i == 0) return false;
        }
        return true;
    }
}