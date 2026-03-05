package com.example.listycity;

import java.util.Objects;

/**
 * This is a class that defines a City.
 */
public class City implements Comparable<City> {
    /**
     * The city name.
     */
    private final String city;

    /**
     * The province name.
     */
    private final String province;

    /**
     * Constructs a {@link City} using a city and province.
     *
     * @param city     The city name.
     * @param province The province name.
     */
    public City(String city, String province) {
        this.city = city;
        this.province = province;
    }

    /**
     * Gets the city name.
     *
     * @return The city name.
     */
    public String getCityName() {
        return this.city;
    }

    /**
     * Gets the province name.
     *
     * @return The province name.
     */
    public String getProvinceName() {
        return this.province;
    }

    /**
     * Compares this {@link City} to another city by city name (lexicographically).
     *
     * @param other The other city to compare against.
     * @return A negative value, 0, or a positive value depending on ordering.
     */
    @Override
    public int compareTo(City other) {
        return this.city.compareTo(other.getCityName());
    }

    /**
     * Checks if this {@link City} is equal to another object.
     *
     * @param o The other object.
     * @return True if the other object is a {@link City} with the same city and province.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof City)) return false;
        City other = (City) o;
        return Objects.equals(city, other.city) && Objects.equals(province, other.province);
    }

    /**
     * Generates a hash code for this {@link City} based on its fields.
     *
     * @return The hash code value.
     */
    @Override
    public int hashCode() {
        return Objects.hash(city, province);
    }
}
