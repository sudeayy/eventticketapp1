package com.example.eventticketapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.GridLayout;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class SeatActivity extends AppCompatActivity {

    GridLayout seatGrid;
    Button btnPay;

    int selectedSeat = 0;
    int totalPrice = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_seat);

        seatGrid = findViewById(R.id.seatGrid);
        btnPay = findViewById(R.id.btnPay);


        for (int i = 1; i <= 12; i++) {

            Button seat = new Button(this);
            seat.setText("Seat " + i);

            int seatNumber = i;

            seat.setOnClickListener(v -> {

                int seatPrice;


                if (seatNumber >= 1 && seatNumber <= 4) {
                    seatPrice = 500;
                } else if (seatNumber >= 5 && seatNumber <= 8) {
                    seatPrice = 250;
                } else {
                    seatPrice = 100;
                }

                selectedSeat++;
                totalPrice += seatPrice;

                seat.setEnabled(false);
            });

            seatGrid.addView(seat);
        }

        btnPay.setOnClickListener(v -> {

            if (selectedSeat == 0) {
                Toast.makeText(this, "Lütfen koltuk seçiniz", Toast.LENGTH_SHORT).show();
                return;
            }

            Intent intent = new Intent(SeatActivity.this, PaymentActivity.class);
            intent.putExtra("seatCount", selectedSeat);
            intent.putExtra("totalPrice", totalPrice);
            startActivity(intent);
        });
    }
}
