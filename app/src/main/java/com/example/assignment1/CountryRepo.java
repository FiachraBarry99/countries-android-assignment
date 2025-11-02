package com.example.assignment1;

import android.content.Context;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.Type;
import java.util.List;

public class CountryRepo {

    private static List<Country> cachedCountries = null;

    public static List<Country> getCountries(Context context) {
        if (cachedCountries != null) {
            return cachedCountries;
        }

        try (InputStreamReader reader = new InputStreamReader(context.getResources().openRawResource(R.raw.countries))) {
            Type listType = new TypeToken<List<Country>>(){}.getType();
            cachedCountries = new Gson().fromJson(reader, listType);
        } catch (IOException e) {
            throw new RuntimeException("Error reading countries.json", e);
        }

        for (Country country : cachedCountries) {
            int flagID = context.getResources().getIdentifier(
                    country.flag,
                    "drawable",
                    context.getPackageName()
            );
            country.flagImageID = flagID;

            int largeID = context.getResources().getIdentifier(
                    country.largeImage,
                    "drawable",
                    context.getPackageName()
            );
            country.largeImageID = largeID;
        }

        return cachedCountries;
    }
}
