## Summary

This app contains info on several countries. Users can find out more info about the countries by navigating through the various activities as well as viewing info from the web.

This app was tested on Medium Phone API 36.1

## Activity List

Activity 1 -> LandingActivity.java  

Activity 2 -> BasicDetailsActivity.java  

Activity 3 -> MoreDetailsActivity.java  

Activity 4 -> WikiPageActivity.java  

---

### Cross Activity Implementation

A few design choices were shared across all activities to keep things consistent. This app makes use of `CardView` a lot for good UI design. There is also a custom button implementation used throughout the app that itself wraps `MaterialButton`. This is to allow for implementation of features such as setting the text to "Loading..." and changing the colour after clicking without needing to reimplement it everywhere.

Between activities there is an animation which is based on the shared element of the country flag. This is done by passing in `options` to the intent and through the use of the `android:transitionName="flag_transition"` to mark shared elements.

### LandingActivity

This is the entry point to the application and contains the list of all of the countries in the app displayed in a ListView.

The list of countries is retrieved from the `CountryRepo` class which has a method called `getCountries` to retrieve a list of all countries. It does this by reading from `res/raw/countries.json` using Gson. It returns a List of `Country` objects which is a simple data class. It also implements caching of this countries list in its `cachedCountries` attribute. The `Country` class exposes all its attributes which is not ideal as then anything can modify them but it is much simpler than implementing getters and setters for each attribute.

There is a custom data adapter called `CountryAdapter` which handles inflating the list items. The layout for each list item is defined in `res/layout/item_country.xml`. Each list item contains a favourite image button, the country name and continent, and a flag icon. The favouriting functionality is handled by a class called `FavouritesManager` which stores favourited countries in a Shared Preference and exposes methods to add, get and remove favourites.

There is also a button which allows users to filter the list to only show favourited countries. It does this by opening the LandingActivity again and passing the `favouritesOnly` flag set to `true` in the intent. This filters the `displayCountries` list so it only contains favourited countries.

If users want to move to the next activity they should click on a list item and they will be brought to the `BasicDetails` activity. As the `Country` class extends `Serializable` the clicked country can simply be placed into the intent directly.

---

### BasicDetailsActivity

This activity contains a large picture related to the country (mostly maps) as well as the flag again and a preview of the long text description. To learn more and see more details the user can click the More Details button which will open the next activity.

---

### MoreDetailsActivity

This activity contains some statistics about the country in a TableLayout as well as the full text description. Users can click the View Web Info to move to the next activity

---

### WikiPageActivity

This activity contains a WebView that opens to the wikipedia page for the selected country. Users can scroll and browse wikipedia through this WebView but if they attempt to leave Wikipedia they will receive a Toast message saying "Navigation Blocked". This is done by overriding the `shouldOverrideUrlLoading` method of the `WebViewClient`.

This activity also contains two more buttons. One will redirect users through the default search method to a search for the selected country. The other will send users to the default mapping application with a geographical URI for the selected country.
