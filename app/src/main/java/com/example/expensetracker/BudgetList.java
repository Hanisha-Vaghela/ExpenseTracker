package com.example.expensetracker;

public class BudgetList {

    String categoryName;
    double limit, spent;

    public BudgetList(String categoryName, double limit, double spent) {
        this.categoryName = categoryName;
        this.limit = limit;
        this.spent = spent;
    }
}
