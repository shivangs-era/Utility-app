package com.example.utilityapp;

import android.os.Bundle;
import android.speech.tts.TextToSpeech;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class CalculatorActivity extends AppCompatActivity implements TextToSpeech.OnInitListener {
    private TextView tvDisplay;
    private StringBuilder currentExpression = new StringBuilder();
    private TextToSpeech tts;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_calculator);

        tvDisplay = findViewById(R.id.tvDisplay);
        tts = new TextToSpeech(this, this);

        setNumericListeners();
        setOperatorListeners();

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        // Changed from btnC to btnAC
        findViewById(R.id.btnAC).setOnClickListener(v -> {
            currentExpression.setLength(0);
            tvDisplay.setText("0");
        });

        findViewById(R.id.btnDel).setOnClickListener(v -> {
            if (currentExpression.length() > 0) {
                currentExpression.deleteCharAt(currentExpression.length() - 1);
                tvDisplay.setText(currentExpression.length() == 0 ? "0" : currentExpression.toString());
            }
        });

        // Changed from btnEqual to btnEquals
        findViewById(R.id.btnEquals).setOnClickListener(v -> calculateResult());
    }

    private void setNumericListeners() {
        int[] ids = {R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4, R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9, R.id.btnDot};
        View.OnClickListener listener = v -> {
            Button b = (Button) v;
            currentExpression.append(b.getText());
            tvDisplay.setText(currentExpression.toString());
        };
        for (int id : ids) findViewById(id).setOnClickListener(listener);
    }

    private void setOperatorListeners() {
        // Changed btnSub, btnMul, btnDiv to match XML
        int[] ids = {R.id.btnAdd, R.id.btnSubtract, R.id.btnMultiply, R.id.btnDivide};
        View.OnClickListener listener = v -> {
            Button b = (Button) v;
            currentExpression.append(" ").append(b.getText()).append(" ");
            tvDisplay.setText(currentExpression.toString());
        };
        for (int id : ids) findViewById(id).setOnClickListener(listener);
    }

    private void calculateResult() {
        try {
            String expression = currentExpression.toString();
            double result = evaluate(expression);
            String resultStr = String.valueOf(result);
            if (resultStr.endsWith(".0")) {
                resultStr = resultStr.substring(0, resultStr.length() - 2);
            }
            tvDisplay.setText(resultStr);
            speakResult(resultStr);
            currentExpression.setLength(0);
            currentExpression.append(resultStr);
        } catch (Exception e) {
            Toast.makeText(this, "Invalid Expression", Toast.LENGTH_SHORT).show();
        }
    }

    private double evaluate(String expression) {
        String[] tokens = expression.split(" ");
        if (tokens.length < 3) return Double.parseDouble(expression);

        double res = Double.parseDouble(tokens[0]);
        for (int i = 1; i < tokens.length; i += 2) {
            String op = tokens[i];
            double nextVal = Double.parseDouble(tokens[i + 1]);
            switch (op) {
                case "+": res += nextVal; break;
                case "-": res -= nextVal; break;
                case "*": res *= nextVal; break;
                case "/": res /= nextVal; break;
            }
        }
        return res;
    }

    private void speakResult(String text) {
        if (tts != null) {
            tts.speak("The result is " + text, TextToSpeech.QUEUE_FLUSH, null, null);
        }
    }

    @Override
    public void onInit(int status) {
        if (status == TextToSpeech.SUCCESS) {
            tts.setLanguage(Locale.US);
        }
    }

    @Override
    protected void onDestroy() {
        if (tts != null) {
            tts.stop();
            tts.shutdown();
        }
        super.onDestroy();
    }
}