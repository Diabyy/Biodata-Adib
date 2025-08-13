package com.example.masdiazt;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

public class CountActivity extends AppCompatActivity{
    private TextView textView;
    private Button buttonToast, buttonCount;
    private int count = 0;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.count_main);



        textView = findViewById(R.id.textViewNumber);
        buttonToast = findViewById(R.id.buttonToast);
        buttonCount = findViewById(R.id.buttonCount);
        // button
        buttonCount.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                count++;
                textView.setText(String.valueOf(count));
            }
        });
        // Button3
        buttonToast.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                count = 0;
                textView.setText(String.valueOf(count));
                Toast.makeText(CountActivity.this, "Berhasil ke reset", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
