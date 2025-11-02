package com.example.assignment1;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityOptionsCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class BasicDetailsActivity extends AppCompatActivity {

    ImageView largeImageView;
    ImageView flagImageView;
    TextView shortDescription;
    Button moreDetailsButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_basic_details);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        largeImageView = findViewById(R.id.largeImageView);
        flagImageView = findViewById(R.id.flagImageView);
        shortDescription = findViewById(R.id.shortDescription);
        moreDetailsButton = findViewById(R.id.button);

        Country country = (Country) getIntent().getSerializableExtra("country");

        if (country != null){
            largeImageView.setImageResource(country.largeImageID);
            flagImageView.setImageResource(country.flagImageID);
            shortDescription.setText(country.description);

            moreDetailsButton.setOnClickListener(v -> {
                Intent intent = new Intent(this, MoreDetailsActivity.class);
                intent.putExtra("country", country);

                ActivityOptionsCompat options = ActivityOptionsCompat.makeSceneTransitionAnimation(
                        this,
                        flagImageView,
                        "flag_transition"
                );

                startActivity(intent, options.toBundle());
            });
        }



    }
}