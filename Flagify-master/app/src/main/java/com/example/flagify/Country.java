package com.example.flagify;

public class Country {
    public String name;
    public String capital;  // optional if you want to keep capital
    public String flagUrl;

    public Country(String name, String flagUrl) {
        this.name = name;
        this.flagUrl = flagUrl;
    }

    public Country(String name, String capital, String flagUrl) {
        this.name = name;
        this.capital = capital;
        this.flagUrl = flagUrl;
    }
}
