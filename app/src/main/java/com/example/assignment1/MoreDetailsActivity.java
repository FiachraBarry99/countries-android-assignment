package com.example.assignment1;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MoreDetailsActivity extends AppCompatActivity {
    ImageView flagImageView;
    TextView description;
    Button button;

    TextView name;
    TextView capital;
    TextView continent;
    TextView population;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_more_details);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        flagImageView = findViewById(R.id.flagImageView);
        description = findViewById(R.id.description);
        button = findViewById(R.id.button);

        name = findViewById(R.id.countryName);
        capital = findViewById(R.id.countryCapital);
        continent = findViewById(R.id.countryContinent);
        population = findViewById(R.id.countryPopulation);

        Country country = (Country) getIntent().getSerializableExtra("country");

        if (country != null){
            flagImageView.setImageResource(country.flagImageID);
            description.setText(country.description);
            name.setText(country.name);
            capital.setText(country.capital);
            continent.setText(country.continent);

            String populationString = String.format("%,d", country.population);
            population.setText(populationString);

            button.setOnClickListener(v -> {
                Intent intent = new Intent(this, WikiPageActivity.class);
                intent.putExtra("country", country);
                startActivity(intent);
            });
        }

    }
}