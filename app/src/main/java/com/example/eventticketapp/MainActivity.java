package com.example.eventticketapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.app.DatePickerDialog;
import java.util.Calendar;
import android.widget.Toast;
import android.widget.NumberPicker;



import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Spinner spinnerEvent;
    EditText edtDate;
    Button btnSeat;
    NumberPicker numberPicker;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        numberPicker = findViewById(R.id.numberPicker);
        numberPicker.setMinValue(0);
        numberPicker.setMaxValue(12);
        numberPicker.setValue(0);


        spinnerEvent = findViewById(R.id.spinnerEvent);
        edtDate = findViewById(R.id.edtDate);
        btnSeat = findViewById(R.id.btnSeat);

        String[] events = {"Concert", "Theatre", "Festival"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, events);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerEvent.setAdapter(adapter);
        edtDate.setOnClickListener(v -> {

            Calendar calendar = Calendar.getInstance();
            int year = calendar.get(Calendar.YEAR);
            int month = calendar.get(Calendar.MONTH);
            int day = calendar.get(Calendar.DAY_OF_MONTH);

            DatePickerDialog datePickerDialog = new DatePickerDialog(
                    MainActivity.this,
                    (view, selectedYear, selectedMonth, selectedDay) -> {

                        String date = selectedDay + "/" +
                                (selectedMonth + 1) + "/" +
                                selectedYear;

                        edtDate.setText(date);
                    },
                    year, month, day
            );

            datePickerDialog.show();
        });


        btnSeat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                int ticketCount = numberPicker.getValue();

                if (ticketCount == 0) {
                    Toast.makeText(MainActivity.this,
                            "Lütfen bilet sayısı seçiniz",
                            Toast.LENGTH_SHORT).show();
                    return;
                }

                Intent intent = new Intent(MainActivity.this, SeatActivity.class);
                intent.putExtra("ticketCount", ticketCount);
                startActivity(intent);
            }
        });

    }
}
