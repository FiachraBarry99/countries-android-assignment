package com.example.assignment1;

import android.content.Context;
import android.content.SharedPreferences;

import java.util.HashSet;
import java.util.Set;

public class FavouritesManager {
    private final String KEY_FAVOURITES = "favourites";
    private SharedPreferences prefs;

    public FavouritesManager(Context context) {
        String PREFS_NAME = "favourites_prefs";
        prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
    }

    public Set<String> getFavourites() {
        return prefs.getStringSet(KEY_FAVOURITES, new HashSet<>());
    }

    public void addFavourite(String countryName) {
        Set<String> favourites = new HashSet<>(getFavourites());
        favourites.add(countryName);
        prefs.edit().putStringSet(KEY_FAVOURITES, favourites).apply();
    }

    public void removeFavourite(String countryName) {
        Set<String> favourites = new HashSet<>(getFavourites());
        favourites.remove(countryName);
        prefs.edit().putStringSet(KEY_FAVOURITES, favourites).apply();
    }

    public boolean isFavourite(String countryName) {
        return getFavourites().contains(countryName);
    }
}
