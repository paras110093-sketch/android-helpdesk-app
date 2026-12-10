package com.parasjain.helpdesk;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

/** Shows the list of tickets on screen. */
public class TicketAdapter extends RecyclerView.Adapter<TicketAdapter.TicketViewHolder> {

    public interface Listener {
        void onStatusClick(Ticket ticket);
        void onDeleteClick(Ticket ticket);
    }

    private final List<Ticket> tickets = new ArrayList<>();
    private final Listener listener;

    public TicketAdapter(Listener listener) {
        this.listener = listener;
    }

    public void setTickets(List<Ticket> newTickets) {
        tickets.clear();
        tickets.addAll(newTickets);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public TicketViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_ticket, parent, false);
        return new TicketViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TicketViewHolder holder, int position) {
        Ticket t = tickets.get(position);
        holder.title.setText(t.title);
        holder.meta.setText(t.priority + " priority  |  " + t.createdAt);
        holder.meta.setTextColor(priorityColor(t.priority));
        holder.status.setText(t.status);
        holder.status.setOnClickListener(v -> listener.onStatusClick(t));
        holder.delete.setOnClickListener(v -> listener.onDeleteClick(t));
    }

    @Override
    public int getItemCount() {
        return tickets.size();
    }

    private int priorityColor(String priority) {
        switch (priority) {
            case "High": return Color.parseColor("#C62828");
            case "Medium": return Color.parseColor("#EF6C00");
            default: return Color.parseColor("#2E7D32");
        }
    }

    static class TicketViewHolder extends RecyclerView.ViewHolder {
        final TextView title, meta;
        final Button status, delete;

        TicketViewHolder(@NonNull View itemView) {
            super(itemView);
            title = itemView.findViewById(R.id.tvTitle);
            meta = itemView.findViewById(R.id.tvMeta);
            status = itemView.findViewById(R.id.btnStatus);
            delete = itemView.findViewById(R.id.btnDelete);
        }
    }
}
