package com.r.m.f.r;

import android.os.Bundle;
import android.widget.Toast;
import com.r.m.f.r.databinding.Level7Binding;
import java.util.ArrayList;
import java.util.List;

public class level7 extends BaseActivity {

    private Level7Binding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = Level7Binding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setupToolbar("شمارنده");

        binding.bt1.setOnClickListener(v -> {
            String input = binding.et1.getText().toString().trim();
            if (input.isEmpty()) {
                Toast.makeText(this, "لطفاً عددی وارد کنید", Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                int number = Integer.parseInt(input);
                if (number <= 0) {
                    Toast.makeText(this, "لطفاً عدد مثبت وارد کنید", Toast.LENGTH_SHORT).show();
                    return;
                }
                
                List<Integer> list = getDivisors(number);
                String result = list.toString().replace("[", "").replace("]", "");
                binding.tv1.setText(result);
                
            } catch (NumberFormatException e) {
                Toast.makeText(this, "ورودی نامعتبر!", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private List<Integer> getDivisors(int n) {
        List<Integer> list = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            if (n % i == 0) {
                list.add(i);
            }
        }
        return list;
    }
}