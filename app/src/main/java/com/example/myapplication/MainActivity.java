package com.example.myapplication;


import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "MainActivity";
    private ListView listViewRates;
    private EditText editTextCurrencyCode;
    private List<CurrencyRate> allRates = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        listViewRates = findViewById(R.id.listViewRates);
        editTextCurrencyCode = findViewById(R.id.editTextCurrencyCode);
        new DataLoader(this, "https://www.floatrates.com/daily/usd.json").start();
    }


    public void buttonFilterOnClick(View view) {
        Log.d(TAG, "buttonFilterOnClick called");
        String currencyCode = editTextCurrencyCode.getText().toString();
        List<CurrencyRate> filteredRates = new ArrayList<>();

        for (int i = 0; i < allRates.size(); i++) {
            if (allRates.get(i).getCurrencyCode().equalsIgnoreCase(currencyCode)) {
                filteredRates.add(allRates.get(i));
            }
        }

        ArrayAdapter<CurrencyRate> adapter = new ArrayAdapter<>(
                this, android.R.layout.simple_list_item_1, filteredRates);
        listViewRates.setAdapter(adapter);
    }

    public void showRates(String jsonData) {
        Log.d(TAG, "showRates called");
        Parser parser = new Parser();
        allRates = parser.parseRates(jsonData);
        ArrayAdapter<CurrencyRate> adapter = new ArrayAdapter<>(
                this, android.R.layout.simple_list_item_1, allRates);
        listViewRates.setAdapter(adapter);
    }
}