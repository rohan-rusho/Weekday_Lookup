package com.emirhany.galatasaray;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private EditText inputDate;
    private Button btnFind, btnReset;
    private TextView textResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inputDate = findViewById(R.id.inputDate);
        btnFind = findViewById(R.id.btnFind);
        btnReset = findViewById(R.id.btnReset);
        textResult = findViewById(R.id.textResult);

        btnFind.setOnClickListener(v -> {
            String dateStr = inputDate.getText().toString().trim();

            if (TextUtils.isEmpty(dateStr)) {
                textResult.setText("Please enter a date.");
                return;
            }

            String dayOfWeek = getDayOfWeek(dateStr);
            if (dayOfWeek == null) {
                textResult.setText("Please enter a valid date (e.g. 2025-10-07).");
            } else {
                textResult.setText(dayOfWeek);
            }
        });

        btnReset.setOnClickListener(v -> {
            inputDate.setText("");
            textResult.setText("Result will appear here.");
        });
    }

    // Accepts date in "yyyy-MM-dd" format
    private String getDayOfWeek(String dateStr) {
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
        try {
            Date date = format.parse(dateStr);
            SimpleDateFormat dayFormat = new SimpleDateFormat("EEEE", Locale.US);
            return dayFormat.format(date);
        } catch (ParseException e) {
            return null;
        }
    }
}