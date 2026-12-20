package com.r.m.f.r;

import android.os.Bundle;
import android.widget.Toast;
import com.r.m.f.r.databinding.Level9Binding;

public class level9 extends BaseActivity {

    private Level9Binding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = Level9Binding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setupToolbar("گسترده نویس");

        binding.btn1.setOnClickListener(v -> {
            String input = binding.etxt1.getText().toString().trim();
            if (input.isEmpty()) {
                Toast.makeText(this, "لطفاً عددی وارد کنید", Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                // استفاده از String برای مدیریت اعداد بسیار بزرگ
                if (!input.matches("\\d+")) {
                    Toast.makeText(this, "فقط عدد وارد کنید", Toast.LENGTH_SHORT).show();
                    return;
                }
                
                String expanded = getExpandedForm(input);
                binding.txt1.setText(expanded);
                
            } catch (Exception e) {
                Toast.makeText(this, "خطا در پردازش", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private String getExpandedForm(String num) {
        StringBuilder sb = new StringBuilder();
        int len = num.length();
        boolean first = true;
        
        for (int i = 0; i < len; i++) {
            char digit = num.charAt(i);
            if (digit != '0') {
                if (!first) {
                    sb.append(" + ");
                }
                sb.append(digit);
                for (int j = 0; j < len - 1 - i; j++) {
                    sb.append('0');
                }
                first = false;
            }
        }
        
        return sb.length() == 0 ? "0" : sb.toString();
    }
}