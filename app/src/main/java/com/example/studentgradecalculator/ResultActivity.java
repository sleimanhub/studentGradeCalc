package com.example.studentgradecalculator;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.telephony.SmsManager;
import android.widget.*;
import android.Manifest;
import android.content.pm.PackageManager;
import androidx.core.app.ActivityCompat;

public class ResultActivity extends AppCompatActivity {

    TextView tvResult;
    Button btnSendSms;

    String name, phone, total, grade;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        tvResult = findViewById(R.id.tvResult);
        btnSendSms = findViewById(R.id.btnSendSms);

        Bundle bundle = getIntent().getExtras();
        if (bundle != null) {
            name = bundle.getString("name");
            phone = bundle.getString("phone");
            total = bundle.getString("total");
            grade = bundle.getString("grade");

            tvResult.setText(name + " obtained " + total + "% marks.\nGrade: " + grade);
        }

        btnSendSms.setOnClickListener(v -> {
            if (ActivityCompat.checkSelfPermission(this, Manifest.permission.SEND_SMS) != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.SEND_SMS}, 1);
            } else {
                sendSms();
            }
        });
    }

    private void sendSms() {
        try {
            SmsManager sms = SmsManager.getDefault();
            String message = name + " obtained " + total + "% marks. Grade: " + grade;
            sms.sendTextMessage(phone, null, message, null, null);
            Toast.makeText(this, "SMS sent successfully!", Toast.LENGTH_SHORT).show();
        } catch (Exception e) {
            Toast.makeText(this, "Failed to send SMS.", Toast.LENGTH_SHORT).show();
        }
    }
}
