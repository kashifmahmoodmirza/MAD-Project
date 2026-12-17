package com.example.assignment2.data;

import android.content.Context;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/**
 * Model for a learning resource. Data is loaded from an external file
 * (assets/resources.json) and shown in a GridView on the Resources tab.
 */
public class LearningResource {

    private final String title;
    private final String category;
    private final String url;

    public LearningResource(String title, String category, String url) {
        this.title = title;
        this.category = category;
        this.url = url;
    }

    public String getTitle() {
        return title;
    }

    public String getCategory() {
        return category;
    }

    public String getUrl() {
        return url;
    }

    /** Reads and parses assets/resources.json. */
    public static List<LearningResource> loadFromAssets(Context context) throws IOException, JSONException {
        String json;
        try (InputStream is = context.getAssets().open("resources.json");
             ByteArrayOutputStream out = new ByteArrayOutputStream()) {
            byte[] buffer = new byte[4096];
            int read;
            while ((read = is.read(buffer)) != -1) {
                out.write(buffer, 0, read);
            }
            json = new String(out.toByteArray(), StandardCharsets.UTF_8);
        }
        JSONArray array = new JSONArray(json);
        List<LearningResource> list = new ArrayList<>();
        for (int i = 0; i < array.length(); i++) {
            JSONObject obj = array.getJSONObject(i);
            list.add(new LearningResource(
                    obj.getString("title"),
                    obj.optString("category"),
                    obj.optString("url")));
        }
        return list;
    }
}
