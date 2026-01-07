package com.example.eventticketapp;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class PaymentActivity extends AppCompatActivity {

    TextView txtSeat, txtTotal;
    Button btnPayNow;

    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_payment);

        txtSeat = findViewById(R.id.txtSeat);
        txtTotal = findViewById(R.id.txtTotal);
        btnPayNow = findViewById(R.id.btnPayNow);

        db = new DatabaseHelper(this);

        int seatCount = getIntent().getIntExtra("seatCount", 0);
        int totalPrice = getIntent().getIntExtra("totalPrice", 0);

        txtSeat.setText("Selected Seats: " + seatCount);
        txtTotal.setText("Total Price: " + totalPrice + " ₺");

        btnPayNow.setOnClickListener(v -> {

            // ---------- SQLITE INSERT ----------
            boolean inserted = db.insertTicket(
                    "Concert",
                    seatCount,
                    totalPrice
            );

            if (inserted) {
                Toast.makeText(this,
                        "Payment Successful & Saved to SQLite",
                        Toast.LENGTH_LONG).show();

                showAllTickets();
            } else {
                Toast.makeText(this,
                        "SQLite Error",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }


    private void showAllTickets() {

        Cursor cursor = db.getAllTickets();

        if (cursor.getCount() == 0) {
            Toast.makeText(this,
                    "No data found",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        StringBuilder buffer = new StringBuilder();

        while (cursor.moveToNext()) {
            buffer.append("ID: ").append(cursor.getInt(0)).append("\n");
            buffer.append("Event: ").append(cursor.getString(1)).append("\n");
            buffer.append("Seat Count: ").append(cursor.getInt(2)).append("\n");
            buffer.append("Total Price: ").append(cursor.getInt(3)).append(" ₺\n\n");
        }

        Toast.makeText(this,
                buffer.toString(),
                Toast.LENGTH_LONG).show();
    }
}
