package com.example.listycitylab3;

public class City {
    private String name;
    private String province;

    public City() {
        // Required public no-arg constructor for Firestore
    }

    public City(String name, String province) {
        this.name = name;
        this.province = province;
    }

    public String getName() {
        return name;
    }

    public String getProvince() {
        return province;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setProvince(String province) {
        this.province = province;
    }

    @Override
    public String toString() {
        if (province == null || province.trim().isEmpty()) {
            return name;
        }
        return name + ", " + province;
    }
}
