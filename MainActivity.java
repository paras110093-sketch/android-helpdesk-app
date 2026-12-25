package com.parasjain.helpdesk;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class MainActivity extends AppCompatActivity implements TicketAdapter.Listener {

    private static final String[] PRIORITIES = {"High", "Medium", "Low"};
    private static final String[] FILTERS = {"All", "Open", "In Progress", "Resolved"};

    private TicketDbHelper db;
    private TicketAdapter adapter;
    private EditText etTitle, etSearch;
    private Spinner spPriority, spFilter;
    private TextView tvSummary, tvEmpty;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        db = new TicketDbHelper(this);
        etTitle = findViewById(R.id.etTitle);
        etSearch = findViewById(R.id.etSearch);
        spPriority = findViewById(R.id.spPriority);
        spFilter = findViewById(R.id.spFilter);
        tvSummary = findViewById(R.id.tvSummary);
        tvEmpty = findViewById(R.id.tvEmpty);
        Button btnAdd = findViewById(R.id.btnAdd);

        spPriority.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, PRIORITIES));
        spFilter.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, FILTERS));
        spPriority.setSelection(1); // Medium by default

        RecyclerView recycler = findViewById(R.id.recyclerTickets);
        recycler.setLayoutManager(new LinearLayoutManager(this));
        adapter = new TicketAdapter(this);
        recycler.setAdapter(adapter);

        btnAdd.setOnClickListener(v -> addTicket());

        etSearch.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) { }
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) { refresh(); }
            @Override public void afterTextChanged(Editable s) { }
        });
        spFilter.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override public void onItemSelected(AdapterView<?> parent, View view, int position, long id) { refresh(); }
            @Override public void onNothingSelected(AdapterView<?> parent) { }
        });

        refresh();
    }

    private void addTicket() {
        String title = etTitle.getText().toString().trim();
        if (title.isEmpty()) {
            etTitle.setError("Describe the problem");
            return;
        }
        db.addTicket(title, spPriority.getSelectedItem().toString());
        etTitle.setText("");
        Toast.makeText(this, "Ticket added", Toast.LENGTH_SHORT).show();
        refresh();
    }

    /** Reloads the list using the current search text and filter, and updates the summary line. */
    private void refresh() {
        List<Ticket> shown = db.getTickets(etSearch.getText().toString().trim(),
                spFilter.getSelectedItem().toString());
        adapter.setTickets(shown);
        tvEmpty.setVisibility(shown.isEmpty() ? View.VISIBLE : View.GONE);

        List<Ticket> all = db.getTickets("", "All");
        int open = 0, resolved = 0;
        for (Ticket t : all) {
            if (t.status.equals("Open")) open++;
            if (t.status.equals("Resolved")) resolved++;
        }
        tvSummary.setText("Total: " + all.size() + "   Open: " + open + "   Resolved: " + resolved);
    }

    @Override
    public void onStatusClick(Ticket ticket) {
        db.updateStatus(ticket.id, ticket.nextStatus());
        refresh();
    }

    @Override
    public void onDeleteClick(Ticket ticket) {
        new AlertDialog.Builder(this)
                .setTitle("Delete ticket?")
                .setMessage(ticket.title)
                .setPositiveButton("Delete", (dialog, which) -> {
                    db.deleteTicket(ticket.id);
                    refresh();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }
}
