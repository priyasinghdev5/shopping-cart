package com.cart;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.net.HttpURLConnection;
import java.net.URL;

import org.json.JSONObject;

public class PriceClient {

    private static final String BASE_URL =
            "https://equalexperts.github.io/backend-take-home-test-data/";

    public BigDecimal getPrice(String product) {
        try {
            URL url = new URL(BASE_URL + product + ".json");
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");

            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(conn.getInputStream())
            );

            StringBuilder response = new StringBuilder();
            String line;

            while ((line = reader.readLine()) != null) {
                response.append(line);
            }

            reader.close();

            JSONObject json = new JSONObject(response.toString());

            // parse as string → BigDecimal
            return new BigDecimal(json.get("price").toString());

        } catch (Exception e) {
            throw new RuntimeException("Failed to fetch price for " + product, e);
        }
    }
}