package com.example.assignment1;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

class CountryAdapter extends ArrayAdapter<Country> {
    Context context;
    List<Country> countries;
    Set<String> favourites = new HashSet<>();
    FavouritesManager favouritesManager;


    public CountryAdapter(Context context, int layoutToBeInflated, List<Country> countries) {
        super(context, layoutToBeInflated, countries);
        this.context = context;
        this.countries = countries;
        this.favouritesManager = new FavouritesManager(context);
    }

    @NonNull
    @Override
    public View getView(int position, View convertView, @NonNull ViewGroup parent) {
        View row = convertView;
        if (row == null) {
            LayoutInflater inflater = ((Activity) context).getLayoutInflater();
            row = inflater.inflate(R.layout.item_country, parent, false); // <-- pass parent here
        }

        Country country = countries.get(position);

        TextView countryName = row.findViewById(R.id.nameTV);
        TextView continent = row.findViewById(R.id.continentTV);
        ImageView flag = row.findViewById(R.id.flagIV);
        ImageButton favButton = row.findViewById(R.id.favButton);

        countryName.setText(country.name);
        continent.setText(country.continent);
        flag.setImageResource(country.flagImageID);

        if (favouritesManager.isFavourite(country.name)) {
            favButton.setImageResource(R.drawable.star_filled);
        } else {
            favButton.setImageResource(R.drawable.star_empty);
        }

        favButton.setOnClickListener(v -> {
            if (favouritesManager.isFavourite(country.name)) {
                favouritesManager.removeFavourite(country.name);
                favButton.setImageResource(R.drawable.star_empty);
            } else {
                favouritesManager.addFavourite(country.name);
                favButton.setImageResource(R.drawable.star_filled);
            }
        });

        return row;
    }

}
