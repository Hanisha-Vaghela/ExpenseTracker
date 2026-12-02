package com.example.expensetracker;

import android.content.res.ColorStateList;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Locale;

public class BudgetAdapter extends RecyclerView.Adapter<BudgetAdapter.ViewHolder> {

    public interface OnBudgetClick {
        void onEdit(BudgetList item);

        void onDelete(BudgetList item);
    }

    static final int GREEN = 0xFF388E65;
    static final int ORANGE = 0xFFE69138;
    static final int RED = 0xFFD46B6B;

    ArrayList<BudgetList> arrayList;
    OnBudgetClick listener;

    public BudgetAdapter(ArrayList<BudgetList> arrayList, OnBudgetClick listener) {
        this.arrayList = arrayList;
        this.listener = listener;
    }

    static String money(double value) {
        return "₹ " + NumberFormat.getNumberInstance(new Locale("en", "IN")).format(value);
    }

    // Green: safe, Orange: 80% or more used, Red: over budget
    static int statusColor(double spent, double limit) {
        if (spent > limit) return RED;
        if (limit > 0 && spent >= limit * 0.8) return ORANGE;
        return GREEN;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView category, percent, amount, status;
        ProgressBar progress;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            category = itemView.findViewById(R.id.txtBudgetCategory);
            percent = itemView.findViewById(R.id.txtBudgetPercent);
            amount = itemView.findViewById(R.id.txtBudgetAmount);
            status = itemView.findViewById(R.id.txtBudgetStatus);
            progress = itemView.findViewById(R.id.progressBudget);
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_budget, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        BudgetList item = arrayList.get(position);
        int used = (int) Math.floor(item.spent * 100 / item.limit);
        int color = statusColor(item.spent, item.limit);

        holder.category.setText(item.categoryName);
        holder.percent.setText(used + "%");
        holder.amount.setText(money(item.spent) + " of " + money(item.limit));
        holder.progress.setProgress(Math.min(used, 100));
        holder.progress.setProgressTintList(ColorStateList.valueOf(color));

        if (item.spent > item.limit) {
            holder.status.setText("Over budget by " + money(item.spent - item.limit));
        } else {
            holder.status.setText(money(item.limit - item.spent) + " left");
        }
        holder.status.setTextColor(color);

        holder.itemView.setOnClickListener(v -> listener.onEdit(item));
        holder.itemView.setOnLongClickListener(v -> {
            listener.onDelete(item);
            return true;
        });
    }

    @Override
    public int getItemCount() {
        return arrayList.size();
    }
}
