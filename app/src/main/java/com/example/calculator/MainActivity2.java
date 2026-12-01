package com.example.calculator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

import net.objecthunter.exp4j.Expression;
import net.objecthunter.exp4j.ExpressionBuilder;

public class MainActivity2 extends AppCompatActivity implements View.OnClickListener {

    TextView result2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);

        result2 = findViewById(R.id.result2);

        // ID listener
        int[] buttonIds = {
                R.id.sin, R.id.cos, R.id.tan, R.id.log,
                R.id.power, R.id.sqrt, R.id.openpara2, R.id.closepara2,
                R.id.clear2, R.id.per2, R.id.divide2, R.id.mul2,
                R.id.seven2, R.id.eight2, R.id.nine2, R.id.sub2,
                R.id.four2, R.id.five2, R.id.six2, R.id.add2,
                R.id.one2, R.id.two2, R.id.three2, R.id.cut2,
                R.id.basicBtn, R.id.zero2, R.id.dot2, R.id.equal2
        };

        for (int id : buttonIds) {
            Button btn = findViewById(id);
            if (btn != null) {
                btn.setOnClickListener(this);
            }
        }
    }

    @Override
    public void onClick(View v) {
        int id = v.getId();

        // Numbers
        if (id == R.id.zero2) result2.append("0");
        else if (id == R.id.one2) result2.append("1");
        else if (id == R.id.two2) result2.append("2");
        else if (id == R.id.three2) result2.append("3");
        else if (id == R.id.four2) result2.append("4");
        else if (id == R.id.five2) result2.append("5");
        else if (id == R.id.six2) result2.append("6");
        else if (id == R.id.seven2) result2.append("7");
        else if (id == R.id.eight2) result2.append("8");
        else if (id == R.id.nine2) result2.append("9");
        else if (id == R.id.dot2) result2.append(".");

            // Basic Operators
        else if (id == R.id.add2) result2.append("+");
        else if (id == R.id.sub2) result2.append("-");
        else if (id == R.id.mul2) result2.append("*");
        else if (id == R.id.divide2) result2.append("/");
        else if (id == R.id.per2) result2.append("%");
        else if (id == R.id.openpara2) result2.append("(");
        else if (id == R.id.closepara2) result2.append(")");

            // Scientific Functions
        else if (id == R.id.sin) result2.append("sin(");
        else if (id == R.id.cos) result2.append("cos(");
        else if (id == R.id.tan) result2.append("tan(");
        else if (id == R.id.log) result2.append("log(");
        else if (id == R.id.sqrt) result2.append("sqrt(");
        else if (id == R.id.power) result2.append("^");

            // Clear
        else if (id == R.id.clear2) {
            result2.setText("");
        }

        // Backspace
        else if (id == R.id.cut2) {
            String s = result2.getText().toString();
            if (!s.isEmpty()) {
                result2.setText(s.substring(0, s.length() - 1));
            }
        }

        // Go back to Basic Calculator
        else if (id == R.id.basicBtn) {
            finish();
        }

        // Calculate (=)
        else if (id == R.id.equal2) {
            String formula = result2.getText().toString();
            if (formula.isEmpty()) return;

            try {
                Expression expression = new ExpressionBuilder(formula).build();
                double res = expression.evaluate();

                if (res == (long) res) {
                    result2.setText(String.valueOf((long) res));
                } else {
                    result2.setText(String.valueOf(res));
                }
            } catch (Exception e) {
                result2.setText("Error");
            }
        }
    }
}