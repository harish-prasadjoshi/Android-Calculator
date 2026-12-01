package com.example.calculator;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

import net.objecthunter.exp4j.Expression;
import net.objecthunter.exp4j.ExpressionBuilder;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    Button b1, b2, b3, b4, b5, b6, b7, b8, b9, b0, bA, bS, bD, bEqual, bclear,bcut,bM,bPer,bopenpara, bclosepara, bDot, badv;
    TextView t1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Connect Java variables with XML views
        t1 = findViewById(R.id.result);
        b1 = findViewById(R.id.one);
        b2 = findViewById(R.id.two);
        b3 = findViewById(R.id.three);
        b4 = findViewById(R.id.four);
        b5 = findViewById(R.id.five);
        b6 = findViewById(R.id.six);
        b7 = findViewById(R.id.seven);
        b8 = findViewById(R.id.eight);
        b9 = findViewById(R.id.nine);
        b0 = findViewById(R.id.zero);
        bA = findViewById(R.id.add);
        bS = findViewById(R.id.sub);
        bD = findViewById(R.id.divide);
        bEqual = findViewById(R.id.equal);
        bclear = findViewById(R.id.clear);
        bcut = findViewById(R.id.cut);
        bM = findViewById(R.id.mul);
        bPer = findViewById(R.id.per);
        bclosepara = findViewById(R.id.closepara);
        bopenpara = findViewById(R.id.openpara);
        bDot = findViewById(R.id.dot);
        badv = findViewById(R.id.adv);


        // Add click listeners
        b1.setOnClickListener(this);
        b2.setOnClickListener(this);
        b3.setOnClickListener(this);
        b4.setOnClickListener(this);
        b5.setOnClickListener(this);
        b6.setOnClickListener(this);
        b7.setOnClickListener(this);
        b8.setOnClickListener(this);
        b9.setOnClickListener(this);
        b0.setOnClickListener(this);
        bA.setOnClickListener(this);
        bS.setOnClickListener(this);
        bD.setOnClickListener(this);
        bEqual.setOnClickListener(this);
        bclear.setOnClickListener(this);
        bcut.setOnClickListener(this);
        bM.setOnClickListener(this);
        bPer.setOnClickListener(this);
        bopenpara.setOnClickListener(this);
        bclosepara.setOnClickListener(this);
        bDot.setOnClickListener(this);
        badv.setOnClickListener(this);

    }

    @Override
    public void onClick(View v) {
        int id = v.getId();

        // Append numbers to the screen
        if (id == R.id.one) {
            t1.setText(t1.getText()+"1");
        }
        if (id == R.id.two) {
            t1.setText(t1.getText()+"2");
        }
        if (id == R.id.three) {
            t1.setText(t1.getText()+"3");
        }
        if (id == R.id.four) {
            t1.setText(t1.getText()+"4");
        }
        if (id == R.id.five) {
            t1.setText(t1.getText()+"5");
        }
        if (id == R.id.six){
            t1.setText(t1.getText()+"6");
        }
        if (id == R.id.seven) {
            t1.setText(t1.getText()+"7");
        }
        if (id == R.id.eight) {
            t1.setText(t1.getText()+"8");
        }
        if (id == R.id.nine) {
            t1.setText(t1.getText()+"9");
        }
        if (id == R.id.zero) {
            t1.setText(t1.getText()+"0");
        }
        if(id == R.id.dot) {
            t1.setText(t1.getText()+".");
        }

        if (id == R.id.openpara){
            t1.setText(t1.getText()+"(");
        }
        if (id == R.id.closepara){
            t1.setText(t1.getText()+")");
        }
        if (id == R.id.per) {
            t1.setText(t1.getText()+"%");
        }

        // Append operators to the screen
        if (id == R.id.add) {
            t1.setText(t1.getText()+"+");
        }
        if (id == R.id.sub) {
            t1.setText(t1.getText()+"-");
        }
        if (id == R.id.divide) {
            t1.setText(t1.getText()+"/");
        }
        if (id == R.id.mul) {
            t1.setText(t1.getText()+"*");
        }


        // Clear the screen
        if (id == R.id.clear) {
            t1.setText("");
        }

        //Backspace
        if (id == R.id.cut) {
            String s1 = t1.getText().toString();
            if (!s1.isEmpty()) {
                t1.setText(s1.substring(0, s1.length() - 1));
            }
        }

        //Open Advanced Calculator (MainActivity2)
        if(id == R.id.adv) {

            Intent intent = new Intent(MainActivity.this, MainActivity2.class);
            startActivity(intent);
        }

        // Evaluate the full expression when "=" is clicked
        if (id == R.id.equal) {
            String formula = t1.getText().toString();
            if (formula.isEmpty()) return;

            try {
                Expression expression = new ExpressionBuilder(formula).build();
                double result = expression.evaluate();

                // Show whole numbers cleanly (e.g., "5" instead of "5.0")
                if (result == (long) result) {
                    t1.setText(String.valueOf((long) result));
                } else {
                    t1.setText(String.valueOf(result));
                }
            } catch (Exception e) {
                t1.setText("Error");
            }
        }
    }
}