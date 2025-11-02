package com.example.assignment1;

import java.io.Serializable;

public class Country implements Serializable {
    public String name;
    public String continent;
    public String flag;
    public int flagImageID;
    public String largeImage;
    public int largeImageID;
    public String wikiUrl;
    public int population;
    public String description;
    public String capital;

    public Country(String name, String continent, String flag, int flagImageID,
                   String largeImage, int largeImageID, String wikiUrl, int population, String description, String capital) {
        this.name = name;
        this.continent = continent;
        this.flag = flag;
        this.flagImageID = flagImageID;
        this.largeImage = largeImage;
        this.largeImageID = largeImageID;
        this.wikiUrl = wikiUrl;
        this.population = population;
        this.description = description;
        this.capital = capital;
    }
}
