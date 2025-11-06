package com.example.studentgradecalculator;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.*;
import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {

    EditText etName, etId, etSemester, etPhone, etAttendance, etMidterm, etFinal, etQuiz1, etQuiz2, etQuiz3;
    Button btnCalculate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etName = findViewById(R.id.etName);
        etId = findViewById(R.id.etId);
        etSemester = findViewById(R.id.etSemester);
        etPhone = findViewById(R.id.etPhone);
        etAttendance = findViewById(R.id.etAttendance);
        etMidterm = findViewById(R.id.etMidterm);
        etFinal = findViewById(R.id.etFinal);
        etQuiz1 = findViewById(R.id.etQuiz1);
        etQuiz2 = findViewById(R.id.etQuiz2);
        etQuiz3 = findViewById(R.id.etQuiz3);
        btnCalculate = findViewById(R.id.btnCalculate);

        btnCalculate.setOnClickListener(v -> {
            try {
                double attendance = Double.parseDouble(etAttendance.getText().toString());
                double midterm = Double.parseDouble(etMidterm.getText().toString());
                double fin = Double.parseDouble(etFinal.getText().toString());
                double q1 = Double.parseDouble(etQuiz1.getText().toString());
                double q2 = Double.parseDouble(etQuiz2.getText().toString());
                double q3 = Double.parseDouble(etQuiz3.getText().toString());

                double quizAvg = (q1 + q2 + q3) / 3.0;

                // weighted total
                double total = (attendance * 0.10) + (quizAvg * 0.20) + (midterm * 0.30) + (fin * 0.40);

                String grade;
                if (total >= 90) grade = "A";
                else if (total >= 80) grade = "B";
                else if (total >= 70) grade = "C";
                else if (total >= 60) grade = "D";
                else grade = "F";

                DecimalFormat df = new DecimalFormat("0.00");

                // Send data via Intent
                Intent intent = new Intent(MainActivity.this, ResultActivity.class);
                Bundle bundle = new Bundle();
                bundle.putString("name", etName.getText().toString());
                bundle.putString("phone", etPhone.getText().toString());
                bundle.putString("total", df.format(total));
                bundle.putString("grade", grade);
                intent.putExtras(bundle);
                startActivity(intent);

            } catch (Exception e) {
                Toast.makeText(this, "Please fill all fields correctly!", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
