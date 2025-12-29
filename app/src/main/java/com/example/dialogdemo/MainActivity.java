package com.example.dialogdemo;

import android.app.DatePickerDialog;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.app.TimePickerDialog;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.util.Calendar;

public class MainActivity extends AppCompatActivity {

    Button btnAlert, btnCustom, btnProgress, btnDate, btnTime;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // اتصال دکمه‌ها
        btnAlert = findViewById(R.id.btnAlert);
        btnCustom = findViewById(R.id.btnCustom);
        btnProgress = findViewById(R.id.btnProgress);
        btnDate = findViewById(R.id.btnDate);
        btnTime = findViewById(R.id.btnTime);

        // کلیک‌ها
        btnAlert.setOnClickListener(v -> showAlertDialog());
        btnCustom.setOnClickListener(v -> showCustomDialog());
        btnProgress.setOnClickListener(v -> showProgressDialog());
        btnDate.setOnClickListener(v -> showDatePicker());
        btnTime.setOnClickListener(v -> showTimePicker());
    }

    // 1️⃣ AlertDialog
    private void showAlertDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("هشدار");
        builder.setMessage("آیا مطمئن هستید؟");
        builder.setPositiveButton("بله", (dialog, which) ->
                Toast.makeText(this, "تأیید شد", Toast.LENGTH_SHORT).show());
        builder.setNegativeButton("خیر", null);
        builder.show();
    }

    // 2️⃣ Custom Dialog
    private void showCustomDialog() {
        Dialog dialog = new Dialog(this);
        dialog.setContentView(R.layout.dialog_custom);

        Button btnClose = dialog.findViewById(R.id.btnClose);
        btnClose.setOnClickListener(v -> dialog.dismiss());

        dialog.show();
    }

    // 3️⃣ ProgressDialog
    private void showProgressDialog() {
        ProgressDialog progressDialog = new ProgressDialog(this);
        progressDialog.setMessage("در حال بارگذاری...");
        progressDialog.setCancelable(false);
        progressDialog.show();

        // بستن بعد از 2 ثانیه (شبیه‌سازی لود)
        btnProgress.postDelayed(progressDialog::dismiss, 2000);
    }

    // 4️⃣ DatePickerDialog
    private void showDatePicker() {
        Calendar calendar = Calendar.getInstance();

        DatePickerDialog datePickerDialog = new DatePickerDialog(
                this,
                (view, year, month, dayOfMonth) -> {
                    String date = year + "/" + (month + 1) + "/" + dayOfMonth;
                    Toast.makeText(this, date, Toast.LENGTH_SHORT).show();
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
        );

        datePickerDialog.show();
    }

    // 5️⃣ TimePickerDialog
    private void showTimePicker() {
        Calendar calendar = Calendar.getInstance();

        TimePickerDialog timePickerDialog = new TimePickerDialog(
                this,
                (view, hourOfDay, minute) -> {
                    String time = hourOfDay + ":" + minute;
                    Toast.makeText(this, time, Toast.LENGTH_SHORT).show();
                },
                calendar.get(Calendar.HOUR_OF_DAY),
                calendar.get(Calendar.MINUTE),
                true
        );

        timePickerDialog.show();
    }
}
