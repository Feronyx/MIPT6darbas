package com.example.myapplication;

import android.util.Log;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import java.util.ArrayList;
import java.util.List;

public class Parser {

    private static final String TAG = "Parser";

    public List<CurrencyRate> parseRates(String jsonData) {
        Log.d(TAG, "parseRates called");
        List<CurrencyRate> rates = new ArrayList<>();

        try {
            JSONObject root = new JSONObject(jsonData);
            JSONArray names = root.names();

            for (int i = 0; i < names.length(); i++) {
                 String name = names.getString(i);
                 JSONObject item = root.getJSONObject(name);
                 String code = item.getString("code");
                 double rate = item.getDouble("rate");
                 rates.add(new CurrencyRate(code, rate));
            }
        } catch (JSONException e) {
            Log.e(TAG, "parseRates error: " + e.getMessage());
        }

        return rates;
    }
}