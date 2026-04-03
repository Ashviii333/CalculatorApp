package com.example.calculatorapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText num1, num2;
    Button addBtn, subBtn, mulBtn, divBtn;
    TextView resultText;
    Calculator calculator;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        calculator = new Calculator();

        num1 = findViewById(R.id.editTextNumber1);
        num2 = findViewById(R.id.editTextNumber2);
        addBtn = findViewById(R.id.addButton);
        subBtn = findViewById(R.id.subButton);
        mulBtn = findViewById(R.id.mulButton);
        divBtn = findViewById(R.id.divButton);
        resultText = findViewById(R.id.resultTextView);

        addBtn.setOnClickListener(v -> calculate('+'));
        subBtn.setOnClickListener(v -> calculate('-'));
        mulBtn.setOnClickListener(v -> calculate('*'));
        divBtn.setOnClickListener(v -> calculate('/'));

    }

    private void calculate(char operator){
        String val1 = num1.getText().toString();
        String val2 = num2.getText().toString();

        if(val1.isEmpty() || val2.isEmpty()){
            resultText.setText("Please enter both numbers");
            return;
        }

        double n1 = Double.parseDouble(val1);
        double n2 = Double.parseDouble(val2);
        double result = 0;

        switch (operator){
            case '+':
                result = calculator.add(n1,n2);
                break;

            case '-':
                result = calculator.subtract(n1,n2);
                break;

            case '*':
                result = calculator.multiply(n1,n2);
                break;

            case '/':
                try{
                    result = calculator.divide(n1,n2);
                }catch (ArithmeticException e){
                    resultText.setText("Cannot divide by zero");
                    return;
                }
                break;

        }

        resultText.setText("Result: " + result);
    }
}