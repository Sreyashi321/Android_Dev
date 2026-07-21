package com.example.practical2;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    Button add,sub,mul,div;
    EditText num1,num2;
    TextView res;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        num1=findViewById(R.id.editTextNumber1);
        num2=findViewById(R.id.editTextNumber2);
        add=findViewById(R.id.buttonadd);
        sub=findViewById(R.id.buttonsub);
        mul=findViewById(R.id.buttonmul);
        div=findViewById(R.id.buttondiv);
        add.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                double number1= Double.parseDouble(num1.getText().toString());
                double number2= Double.parseDouble(num2.getText().toString());
                double result = number1 + number2 ;
                Toast.makeText(MainActivity.this, "Result of add:" + result, Toast.LENGTH_SHORT).show();
            }
        });
    }
}