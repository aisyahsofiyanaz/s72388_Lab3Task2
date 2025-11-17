package com.example.s72388_lab3task2; // NOTE: Ensure your package name matches your project

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.util.Log; // Good practice for debugging

public class MainActivity extends AppCompatActivity {

    private EditText edtName;
    private Button btnHello;
    private TextView txtResult;

    // NEW components for counting
    private Button btnCount;
    private TextView txtCounter;
    private int clickCount = 0; // State variable to hold the click count (Step 5.c.i)

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // --- Link UI Components ---
        edtName = findViewById(R.id.edtName);
        btnHello = findViewById(R.id.btnHello);
        txtResult = findViewById(R.id.txtResult);

        // Link NEW components
        btnCount = findViewById(R.id.btnCount);
        txtCounter = findViewById(R.id.txtCounter);

        // --- 1. Implement Say Hello Listener (Task 4) ---
        btnHello.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = edtName.getText().toString().trim();

                if (name.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Please enter your name", Toast.LENGTH_SHORT).show();
                } else {
                    txtResult.setText("Hello, " + name + "!");
                }
            }
        });

        // --- 2. Implement Count Clicks Listener (Task 5) ---
        btnCount.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // i. Increase clickCount by 1
                clickCount++;

                // ii. Update the TextView to show the updated number
                txtCounter.setText("Clicks: " + clickCount);

                // iii. Show a Toast message when the count reaches 5
                if (clickCount == 5) {
                    Toast.makeText(MainActivity.this, "You clicked 5 times!", Toast.LENGTH_LONG).show();
                    // Optional: Resetting the count after the Toast is often done here:
                    // clickCount = 0;
                    // txtCounter.setText("Clicks: 0");
                }
            }
        });
    }
}