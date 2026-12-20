package com.r.m.f.r;

import android.os.Bundle;
import android.widget.Toast;
import com.r.m.f.r.databinding.Level16Binding;
import java.util.ArrayList;
import java.util.EmptyStackException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Stack;

public class level16 extends BaseActivity {

    private Level16Binding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = Level16Binding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setupToolbar("محاسبه گر جبری");

        binding.okBtn.setOnClickListener(v -> {
            try {
                String equation = binding.equation.getText().toString().replace(" ", "");
                String variables = binding.variables.getText().toString().replace(" ", "");

                if (equation.isEmpty()) {
                    Toast.makeText(this, "لطفاً معادله را وارد کنید", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (!variables.isEmpty()) {
                    for (String s : variables.split(",")) {
                        String[] parts = s.split("=");
                        if (parts.length == 2) {
                            equation = equation.replaceAll("\\b" + parts[0] + "\\b", parts[1]);
                        }
                    }
                }

                double result = evaluate(equation);
                String resultText = (result == (long) result) ?
                        String.valueOf((long) result) :
                        String.valueOf(result);
                binding.txtView.setText(resultText);

            } catch (ArithmeticException ae) {
                Toast.makeText(this, "خطا: تقسیم بر صفر", Toast.LENGTH_SHORT).show();
            } catch (EmptyStackException | IllegalArgumentException e) {
                Toast.makeText(this, "خطا: فرمول نامعتبر", Toast.LENGTH_SHORT).show();
            } catch (Exception e) {
                Toast.makeText(this, "خطا در ورودی", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private double evaluate(String expression) {
        if (expression == null || expression.isEmpty()) {
            throw new IllegalArgumentException("Expression cannot be empty");
        }
        List<String> tokens = tokenize(expression);
        List<String> postfix = infixToPostfix(tokens);
        return evaluatePostfix(postfix);
    }

    private List<String> tokenize(String expr) {
        List<String> tokens = new ArrayList<>();
        int i = 0;
        while (i < expr.length()) {
            char c = expr.charAt(i);
            if (c == '+' || c == '-' || c == '*' || c == '/' || c == '(' || c == ')') {
                if (c == '-' && (i == 0 || "()+-*/".indexOf(expr.charAt(i - 1)) != -1)) {
                    int j = i + 1;
                    while (j < expr.length() && (Character.isDigit(expr.charAt(j)) || expr.charAt(j) == '.')) {
                        j++;
                    }
                    if (j > i + 1) {
                        tokens.add(expr.substring(i, j));
                        i = j;
                        continue;
                    }
                }
                tokens.add(String.valueOf(c));
                i++;
            } else if (Character.isDigit(c) || c == '.') {
                int j = i;
                while (j < expr.length() && (Character.isDigit(expr.charAt(j)) || expr.charAt(j) == '.')) {
                    j++;
                }
                tokens.add(expr.substring(i, j));
                i = j;
            } else {
                i++;
            }
        }
        return tokens;
    }

    private List<String> infixToPostfix(List<String> tokens) {
        List<String> output = new ArrayList<>();
        Stack<String> stack = new Stack<>();
        Map<String, Integer> precedence = new HashMap<>();
        precedence.put("+", 1);
        precedence.put("-", 1);
        precedence.put("*", 2);
        precedence.put("/", 2);

        for (String token : tokens) {
            if (token.matches("-?\\d+(\\.\\d+)?")) {
                output.add(token);
            } else if (token.equals("(")) {
                stack.push(token);
            } else if (token.equals(")")) {
                while (!stack.isEmpty() && !stack.peek().equals("(")) {
                    output.add(stack.pop());
                }
                if (stack.isEmpty()) throw new IllegalArgumentException("Mismatched parentheses");
                stack.pop();
            } else {
                while (!stack.isEmpty() && precedence.containsKey(stack.peek()) && precedence.get(stack.peek()) >= precedence.get(token)) {
                    output.add(stack.pop());
                }
                stack.push(token);
            }
        }
        while (!stack.isEmpty()) {
            if (stack.peek().equals("(")) throw new IllegalArgumentException("Mismatched parentheses");
            output.add(stack.pop());
        }
        return output;
    }

    private double evaluatePostfix(List<String> postfix) {
        Stack<Double> stack = new Stack<>();
        for (String token : postfix) {
            if (token.matches("-?\\d+(\\.\\d+)?")) {
                stack.push(Double.parseDouble(token));
            } else {
                if (stack.size() < 2) throw new IllegalArgumentException("Invalid expression");
                double b = stack.pop();
                double a = stack.pop();
                switch (token) {
                    case "+": stack.push(a + b); break;
                    case "-": stack.push(a - b); break;
                    case "*": stack.push(a * b); break;
                    case "/":
                        if (b == 0) throw new ArithmeticException("Division by zero");
                        stack.push(a / b);
                        break;
                }
            }
        }
        if (stack.size() != 1) throw new IllegalArgumentException("Invalid expression");
        return stack.pop();
    }
}