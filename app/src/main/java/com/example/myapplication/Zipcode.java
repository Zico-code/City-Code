package com.example.myapplication;

import androidx.annotation.NonNull;

public class Zipcode {
    private final String code;
    private final String city;

    public Zipcode(String code, String city) {
        this.code = code;
        this.city = city;
    }

    public String getCode() {
        return code;
    }

    public String getCity() {
        return city;
    }

    @NonNull
    @Override
    public String toString() {
        return getCode() + " " + getCity();
    }
}
