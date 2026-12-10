package com.parasjain.helpdesk;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/** Stores tickets in a local SQLite database on the phone. */
public class TicketDbHelper extends SQLiteOpenHelper {
    private static final String DB_NAME = "helpdesk.db";
    private static final int DB_VERSION = 1;
    private static final String TABLE = "tickets";

    public TicketDbHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + TABLE + " ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "title TEXT NOT NULL, "
                + "priority TEXT NOT NULL, "
                + "status TEXT NOT NULL, "
                + "created_at TEXT NOT NULL)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE);
        onCreate(db);
    }

    public void addTicket(String title, String priority) {
        ContentValues values = new ContentValues();
        values.put("title", title);
        values.put("priority", priority);
        values.put("status", "Open");
        values.put("created_at", new SimpleDateFormat("dd MMM yyyy, HH:mm", Locale.getDefault()).format(new Date()));
        getWritableDatabase().insert(TABLE, null, values);
    }

    public void updateStatus(long id, String status) {
        ContentValues values = new ContentValues();
        values.put("status", status);
        getWritableDatabase().update(TABLE, values, "id = ?", new String[]{String.valueOf(id)});
    }

    public void deleteTicket(long id) {
        getWritableDatabase().delete(TABLE, "id = ?", new String[]{String.valueOf(id)});
    }

    /** Returns tickets matching the search text and status filter ("All" means no filter), newest first. */
    public List<Ticket> getTickets(String query, String statusFilter) {
        StringBuilder where = new StringBuilder("title LIKE ?");
        List<String> args = new ArrayList<>();
        args.add("%" + query + "%");
        if (!"All".equals(statusFilter)) {
            where.append(" AND status = ?");
            args.add(statusFilter);
        }

        List<Ticket> tickets = new ArrayList<>();
        try (Cursor c = getReadableDatabase().query(TABLE, null, where.toString(),
                args.toArray(new String[0]), null, null, "id DESC")) {
            while (c.moveToNext()) {
                tickets.add(new Ticket(
                        c.getLong(c.getColumnIndexOrThrow("id")),
                        c.getString(c.getColumnIndexOrThrow("title")),
                        c.getString(c.getColumnIndexOrThrow("priority")),
                        c.getString(c.getColumnIndexOrThrow("status")),
                        c.getString(c.getColumnIndexOrThrow("created_at"))));
            }
        }
        return tickets;
    }
}
