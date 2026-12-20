package com.r.m.f.r;

import android.os.Bundle;
import android.widget.Toast;
import com.r.m.f.r.databinding.Level8Binding;

public class level8 extends BaseActivity {

    private Level8Binding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = Level8Binding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setupToolbar("ب.م.م و ک.م.م");

        binding.bt1.setOnClickListener(v -> {
            String s1 = binding.et1.getText().toString().trim();
            String s2 = binding.et2.getText().toString().trim();

            if (s1.isEmpty() || s2.isEmpty()) {
                Toast.makeText(this, "لطفاً هر دو عدد را وارد کنید", Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                long a = Long.parseLong(s1);
                long b = Long.parseLong(s2);

                if (a <= 0 || b <= 0) {
                    Toast.makeText(this, "لطفاً اعداد مثبت وارد کنید", Toast.LENGTH_SHORT).show();
                    return;
                }

                long g = gcd(a, b);
                long l = (a * b) / g;

                String result = "ب.م.م: " + g + "\n" + "ک.م.م: " + l;
                binding.tv1.setText(result);

            } catch (NumberFormatException e) {
                Toast.makeText(this, "ورودی نامعتبر!", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private long gcd(long a, long b) {
        while (b > 0) {
            a %= b;
            long temp = a;
            a = b;
            b = temp;
        }
        return a;
    }
}