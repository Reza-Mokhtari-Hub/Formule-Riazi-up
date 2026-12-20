package com.r.m.f.r;

import android.os.Bundle;
import android.widget.Toast;
import com.r.m.f.r.databinding.Level11Binding;

public class level11 extends BaseActivity {

    private Level11Binding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = Level11Binding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setupToolbar("مشخصات اشکال");

        binding.btn11.setOnClickListener(v -> {
            String input = binding.etxt11.getText().toString().trim();
            if (input.isEmpty()) {
                Toast.makeText(this, "لطفاً تعداد ضلع را وارد کنید", Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                int n = Integer.parseInt(input);
                if (n < 3) {
                    Toast.makeText(this, "تعداد ضلع باید حداقل ۳ باشد", Toast.LENGTH_SHORT).show();
                    return;
                }

                int sumInternal = (n - 2) * 180;
                int sumExternal = 360;
                int totalSum = sumInternal + sumExternal;
                double eachAngle = (double) sumInternal / n;

                binding.txt11.setText("مجموع زوایای داخلی: " + sumInternal + " درجه");
                binding.txt12.setText("مجموع زوایای خارجی: " + sumExternal + " درجه");
                binding.txt13.setText("مجموع زوایای داخلی و خارجی: " + totalSum + " درجه");
                
                String eachAngleStr = (eachAngle == (int) eachAngle) ? 
                        String.valueOf((int) eachAngle) : 
                        String.format("%.2f", eachAngle);
                binding.txt14.setText("اندازه هر زاویه داخلی (منتظم): " + eachAngleStr + " درجه");

            } catch (NumberFormatException e) {
                Toast.makeText(this, "ورودی نامعتبر!", Toast.LENGTH_SHORT).show();
            }
        });
    }
}