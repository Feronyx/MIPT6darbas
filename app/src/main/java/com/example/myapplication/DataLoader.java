package com.example.myapplication;
import android.util.Log;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class DataLoader extends Thread {

    private static final String TAG = "DataLoader";

    private String urlAddress;
    private MainActivity activity;

    public DataLoader(MainActivity activity, String urlAddress) {
        Log.d(TAG, "DataLoader constructor called");
        this.activity = activity;
        this.urlAddress = urlAddress;
    }

    @Override
    public void run() {
        Log.d(TAG, "run called");
        try {
            URL url = new URL(urlAddress);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(connection.getInputStream()));

            String result = "";
            String line;
            while ((line = reader.readLine()) != null) {
                result = result + line;
            }

            reader.close();

            final String jsonData = result;
            activity.runOnUiThread(() -> activity.showRates(jsonData));
        } catch (Exception e) {
            Log.e(TAG, "run error: " + e.getMessage());
        }
    }
}