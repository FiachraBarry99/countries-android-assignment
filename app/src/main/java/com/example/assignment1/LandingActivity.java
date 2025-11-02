package com.example.assignment1;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityOptionsCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class LandingActivity extends AppCompatActivity {

    ListView countryListView;
    List<Country> countries = new ArrayList<>();
    Button filterButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        countryListView = findViewById(R.id.countryListView);
        filterButton = findViewById(R.id.button);

        countries = CountryRepo.getCountries(this);
        List<Country> displayCountries = new ArrayList<>(countries);    // copy of countries list to avoid modifying original

        // handle favourites filtering
        boolean favouritesOnly = getIntent().getBooleanExtra("favouritesOnly", false);
        if (favouritesOnly) {
            FavouritesManager favouritesManager = new FavouritesManager(this);
            ArrayList<String> favourites = new ArrayList<>(favouritesManager.getFavourites());
            displayCountries.removeIf(country -> !favourites.contains(country.name));

            filterButton.setText("Back");
            filterButton.setOnClickListener(v -> {
                finish();
            });
        } else {
            filterButton.setOnClickListener(v -> {
                Intent intent = new Intent(this, LandingActivity.class);
                intent.putExtra("favouritesOnly", true);
                startActivity(intent);
            });
        };


        CountryAdapter countryAdapter = new CountryAdapter(
                this,
                R.layout.item_country,
                displayCountries
        );
        countryListView.setAdapter(countryAdapter);

        countryListView.setOnItemClickListener((parent, view, position, id) -> {
            Country clickedCountry = countries.get(position);
            Intent intent = new Intent(this, BasicDetailsActivity.class);
            intent.putExtra("country", clickedCountry);

            ImageView flagImageView = view.findViewById(R.id.flagIV);

            ActivityOptionsCompat options = ActivityOptionsCompat.makeSceneTransitionAnimation(
                    this,
                    flagImageView,
                    "flag_transition"
            );

            startActivity(intent, options.toBundle());
        });
    }
}