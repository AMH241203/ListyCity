package com.example.listycity;

/**
 * This is a class that defines a City.
 */
public class City implements Comparable<City> {
    private String city;
    private String province;

    /**
     * This is a constructor that takes in a city and a province
     */
    City(String city, String province){
        this.city = city;
        this.province = province;
    }

    /**
     * This is a getter method that returns the city name
     */
    String getCityName(){
        return this.city;
    }

    /**
     * This is a getter method that returns the province name
     */
    String getProvinceName(){
        return this.province;
    }

    /**
     * This is a method that compares two cities
     */
    @Override
    public int compareTo(City a) {
        return this.city.compareTo(a.getCityName()); // this.city refers to the city name
    }
}

