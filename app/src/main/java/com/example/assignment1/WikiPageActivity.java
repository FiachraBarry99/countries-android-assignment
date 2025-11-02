package com.example.assignment1;

import android.app.SearchManager;
import android.content.Intent;
import android.os.Bundle;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class WikiPageActivity extends AppCompatActivity {
    WebView webView;
    TextView title;
    Button searchButton;
    Button mapsButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_wiki_page);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        webView = (WebView) findViewById(R.id.webView);
        title = findViewById(R.id.title);
        searchButton = findViewById(R.id.searchButton);
        mapsButton = findViewById(R.id.mapsButton);

        webView.getSettings().setJavaScriptEnabled(true);
        webView.setVerticalScrollBarEnabled(true);

        Country country = (Country) getIntent().getSerializableExtra("country");

        if (country != null){
            title.setText(country.name + " Wikipedia Page");
            webView.setWebViewClient(new WebViewClient(){
                // prevent navigation away from Wikipedia
                @Override
                public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                    if (request.getUrl().toString().contains("wikipedia.org")) {
                        return false;
                    } else {
                        Toast.makeText(WikiPageActivity.this, "Navigation blocked", Toast.LENGTH_SHORT).show();
                        return true;
                    }
                }
            });
            webView.loadUrl(country.wikiUrl);

            searchButton.setOnClickListener(v -> {
                Intent intent = new Intent(Intent.ACTION_WEB_SEARCH);
                intent.putExtra(SearchManager.QUERY, country.name);
                startActivity(intent);
            });

            mapsButton.setOnClickListener(v -> {
                String uri = "geo:0,0?q=" + country.name;
                Intent intent = new Intent(Intent.ACTION_VIEW, android.net.Uri.parse(uri));
                startActivity(intent);
            });


            };
    }
}