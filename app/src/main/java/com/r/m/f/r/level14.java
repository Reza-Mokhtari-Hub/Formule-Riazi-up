package com.r.m.f.r;

import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import com.r.m.f.r.databinding.Level14Binding;
import java.util.Random;

public class level14 extends BaseActivity {

    private Level14Binding binding;
    private int score = 0;
    private int totalQuestions = 0;
    private int currentNumber;
    private Random random = new Random();
    private CountDownTimer timer;
    private boolean isGameActive = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = Level14Binding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setupToolbar("بازی اعداد اول");
        
        generateNewNumber();
        startTimer();

        binding.aval.setOnClickListener(v -> checkAnswer(true));
        binding.morakb.setOnClickListener(v -> checkAnswer(false));
    }

    private void generateNewNumber() {
        currentNumber = random.nextInt(499) + 2; // 2 to 500
        binding.addd.setText(String.valueOf(currentNumber));
    }

    private void startTimer() {
        timer = new CountDownTimer(60000, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                binding.zman.setText(String.valueOf(millisUntilFinished / 1000));
            }

            @Override
            public void onFinish() {
                isGameActive = false;
                binding.zman.setText("0");
                showResultDialog();
            }
        }.start();
    }

    private void checkAnswer(boolean chosenPrime) {
        if (!isGameActive) return;

        totalQuestions++;
        binding.sovalat.setText(String.valueOf(totalQuestions));

        boolean actuallyPrime = isPrime(currentNumber);

        if (chosenPrime == actuallyPrime) {
            score++;
            Toast.makeText(this, "آفرین! درست بود", Toast.LENGTH_SHORT).show();
        } else {
            score = Math.max(0, score - 1);
            Toast.makeText(this, "اشتباه! دوباره تلاش کن", Toast.LENGTH_SHORT).show();
        }

        binding.emtiaz.setText(String.valueOf(score));
        generateNewNumber();
    }

    private boolean isPrime(int number) {
        if (number < 2) return false;
        for (int i = 2; i <= Math.sqrt(number); i++) {
            if (number % i == 0) return false;
        }
        return true;
    }

    private void showResultDialog() {
        new AlertDialog.Builder(this)
                .setTitle("پایان بازی")
                .setMessage("امتیاز نهایی شما: " + score + " از " + totalQuestions + " سوال")
                .setCancelable(false)
                .setPositiveButton("خروج", (dialog, which) -> finish())
                .setNegativeButton("دوباره", (dialog, which) -> {
                    recreate();
                })
                .setNeutralButton("اشتراک‌گذاری", (dialog, which) -> {
                    shareScore();
                    finish();
                })
                .show();
    }

    private void shareScore() {
        Intent intent = new Intent(Intent.ACTION_SEND);
        intent.setType("text/plain");
        intent.putExtra(Intent.EXTRA_TEXT, "امتیاز من در بازی فرمول ریاضی: " + score + " از " + totalQuestions + " سوال!\nدانلود برنامه از مایکت: https://myket.ir/app/com.r.m.f.r");
        startActivity(Intent.createChooser(intent, "اشتراک‌گذاری با"));
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (timer != null) {
            timer.cancel();
        }
    }
}