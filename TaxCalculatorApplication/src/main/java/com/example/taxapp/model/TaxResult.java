package com.example.taxapp.model;

public class TaxResult {
    private double taxRate;
    private double taxAmount;

    // No-arg constructor
    public TaxResult() {}

    public TaxResult(double taxRate, double taxAmount) {
        this.taxRate = taxRate;
        this.taxAmount = taxAmount;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(double taxRate) {
        this.taxRate = taxRate;
    }

    public double getTaxAmount() {
        return taxAmount;
    }

    public void setTaxAmount(double taxAmount) {
        this.taxAmount = taxAmount;
    }
}
