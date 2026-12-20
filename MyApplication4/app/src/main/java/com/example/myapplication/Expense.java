package com.example.myapplication;

public class Expense {
    public int id;
    public String title;
    public String category;
    public double amount;

    public Expense(int id, String title, String category, double amount) {
        this.id = id;
        this.title = title;
        this.category = category;
        this.amount = amount;
    }
}
