package com.r.m.f.r;

import android.os.Bundle;
import android.widget.Toast;
import com.r.m.f.r.databinding.Level15Binding;
import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;

public class level15 extends BaseActivity {

    private Level15Binding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = Level15Binding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setupToolbar("نماد علمی");

        binding.formatButton.setOnClickListener(v -> {
            String input = binding.inputEditText.getText().toString().trim();
            String sigInput = binding.sigDigitsEditText.getText().toString().trim();

            if (input.isEmpty()) {
                Toast.makeText(this, "لطفاً عددی وارد کنید", Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                BigDecimal bd = new BigDecimal(input);
                String result;

                if (!sigInput.isEmpty()) {
                    int sig = Integer.parseInt(sigInput);
                    if (sig <= 0) {
                        Toast.makeText(this, "تعداد ارقام باید مثبت باشد", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    result = formatScientific(bd, sig);
                } else {
                    result = formatScientific(bd, -1);
                }

                binding.resultTextView.setText(result);

            } catch (Exception e) {
                Toast.makeText(this, "ورودی نامعتبر!", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private String formatScientific(BigDecimal bd, int sig) {
        if (bd.compareTo(BigDecimal.ZERO) == 0) return "0";
        
        if (sig != -1) {
            bd = bd.round(new MathContext(sig, RoundingMode.HALF_UP));
        }
        
        String s = bd.stripTrailingZeros().toEngineeringString();
        // تبدیل به فرمت استاندارد نماد علمی (E)
        if (!s.contains("E")) {
            int exponent = bd.precision() - bd.scale() - 1;
            BigDecimal coefficient = bd.movePointLeft(exponent);
            return coefficient.stripTrailingZeros().toPlainString() + " × 10^" + exponent;
        } else {
            return s.replace("E", " × 10^");
        }
    }
}