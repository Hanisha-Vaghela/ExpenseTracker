package com.example.expensetracker;

import android.content.res.ColorStateList;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Locale;

public class CategoryStatsAdapter extends RecyclerView.Adapter<CategoryStatsAdapter.ViewHolder> {

    ArrayList<CategoryStats> arrayList;

    // Card colors: yellow, blue, orange, green, purple, pink
    private final int[] colors = {0xFFFFE69A, 0xFFAEE2FA, 0xFFFFDCA8,
            0xFFC8EBC4, 0xFFDCCCF5, 0xFFF9C9D6};

    public CategoryStatsAdapter(ArrayList<CategoryStats> arrayList) {
        this.arrayList = arrayList;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView icon;
        TextView percent, name, amount, count;
        ProgressBar progress;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            icon = itemView.findViewById(R.id.imgStatIcon);
            percent = itemView.findViewById(R.id.txtStatPercent);
            name = itemView.findViewById(R.id.txtStatCategory);
            amount = itemView.findViewById(R.id.txtStatAmount);
            progress = itemView.findViewById(R.id.progressStat);
            count = itemView.findViewById(R.id.txtStatCount);
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_category_stats, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        CategoryStats item = arrayList.get(position);
        ColorStateList color = ColorStateList.valueOf(colors[position % colors.length]);

        holder.name.setText(item.categoryName);
        holder.amount.setText(NumberFormat.getNumberInstance(new Locale("en", "IN"))
                .format(item.totalAmount));
        holder.percent.setText(item.percent + "%");
        holder.count.setText(item.transactionCount
                + (item.transactionCount == 1 ? " transaction" : " transactions"));

        holder.icon.setImageResource(R.drawable.ic_bills);
        holder.icon.setBackgroundTintList(color);

        holder.progress.setProgress(item.percent);
        holder.progress.setProgressTintList(color);
        holder.progress.setProgressBackgroundTintList(color.withAlpha(60));
    }

    @Override
    public int getItemCount() {
        return arrayList.size();
    }
}