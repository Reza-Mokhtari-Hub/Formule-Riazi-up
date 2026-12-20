package com.r.m.f.r;

import android.os.Bundle;
import android.widget.Toast;
import com.r.m.f.r.databinding.Level4Binding;

public class level4 extends BaseActivity {

    private Level4Binding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = Level4Binding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setupToolbar("قدر مطلق");

        binding.btnCalculate.setOnClickListener(v -> {
            String input = binding.editNumber.getText().toString().trim();
            if (input.isEmpty()) {
                Toast.makeText(this, "لطفاً عددی وارد کنید", Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                double number = Double.parseDouble(input);
                double absValue = Math.abs(number);
                
                String resultText;
                if (absValue == (long) absValue) {
                    resultText = String.valueOf((long) absValue);
                } else {
                    resultText = String.valueOf(absValue);
                }
                
                binding.txtResult.setText(resultText);
            } catch (NumberFormatException e) {
                Toast.makeText(this, "ورودی معتبر نیست!", Toast.LENGTH_SHORT).show();
            }
        });
    }
}