package com.example.myapplication;
import android.util.Log;

public class CurrencyRate {
    private static final String TAG = "CurrencyRate";
    private String currencyCode;
    private double rate;
    public CurrencyRate(String currencyCode, double rate) {
        Log.d(TAG, "CurrencyRate constructor called");
        this.currencyCode = currencyCode;
        this.rate = rate;
    }

    // getCurrencyCode()
    public String getCurrencyCode() {
        Log.d(TAG, "getCurrencyCode called");
        return currencyCode;
    }

    // getRate()
    public double getRate() {
        Log.d(TAG, "getRate called");
        return rate;
    }
    @Override
    //toString()
    public String toString() {
        Log.d(TAG, "getString called");
        return currencyCode + " - " + rate;
    }
}