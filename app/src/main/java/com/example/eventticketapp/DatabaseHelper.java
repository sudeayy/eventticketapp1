package com.example.eventticketapp;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "EventTicketDB.db";
    private static final int DATABASE_VERSION = 1;

    private static final String TABLE_NAME = "tickets";
    private static final String COL_ID = "id";
    private static final String COL_EVENT = "event";
    private static final String COL_SEAT_COUNT = "seat_count";
    private static final String COL_TOTAL_PRICE = "total_price";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }


    @Override
    public void onCreate(SQLiteDatabase db) {
        String createTable =
                "CREATE TABLE " + TABLE_NAME + " (" +
                        COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                        COL_EVENT + " TEXT, " +
                        COL_SEAT_COUNT + " INTEGER, " +
                        COL_TOTAL_PRICE + " INTEGER)";
        db.execSQL(createTable);
    }


    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }


    public boolean insertTicket(String event, int seatCount, int totalPrice) {

        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();

        values.put(COL_EVENT, event);
        values.put(COL_SEAT_COUNT, seatCount);
        values.put(COL_TOTAL_PRICE, totalPrice);

        long result = db.insert(TABLE_NAME, null, values);
        return result != -1;
    }


    public Cursor getAllTickets() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_NAME, null);
    }
}
