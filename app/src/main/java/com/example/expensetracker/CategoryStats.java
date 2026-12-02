package com.example.expensetracker;

public class CategoryStats {
    String categoryName;
    double totalAmount;
    int transactionCount;
    int percent;
    public CategoryStats(String categoryName, double totalAmount, int transactionCount) {
        this.categoryName = categoryName;
        this.totalAmount = totalAmount;
        this.transactionCount = transactionCount;
    }
}
