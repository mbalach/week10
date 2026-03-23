package com.example.week10;

import android.content.Context;
import android.util.Log;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class JsonUtils {

    private static final String TAG = "JsonUtils";
    public static List<Movie> loadMoviesFromJson(Context context) {
        StringBuilder stringBuilder = new StringBuilder();
        List<Movie> movies = new ArrayList<>();
        try {
            InputStream inputStream = context.getAssets().open("movie_data.json");
            BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
            String line;
            while ((line = reader.readLine()) != null) {
                stringBuilder.append(line);
            }
            String jsonString = stringBuilder.toString();
            JSONArray jsonArray = new JSONArray(jsonString);
            for (int i = 0; i < jsonArray.length(); i++) {
                try {
                    JSONObject jsonObject = jsonArray.getJSONObject(i);
                    String title  = jsonObject.optString("title", "No Title");
                    Integer year  = jsonObject.isNull("year") ? null : jsonObject.optInt("year", 0);
                    String genre  = jsonObject.optString("genre", "No Genre");
                    String poster = jsonObject.optString("posterResource", "No Poster Resource");
                    movies.add(new Movie(title, year, genre, poster));
                } catch (JSONException e) {
                    Log.e(TAG, "Error parsing movie at index " + i, e);
                }
            }
        } catch (IOException e) {
            Log.e(TAG, "Error reading file", e);
        } catch (JSONException e) {
            Log.e(TAG, "Error parsing JSON", e);
        }
        
        return movies;
    }

}
