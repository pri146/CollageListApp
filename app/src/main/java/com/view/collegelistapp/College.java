package com.view.collegelistapp;



public class College {
    private String name;
    private String location;
    private int logoResId;
    private String description;

    public College(String name, String location, int logoResId, String description) {
        this.name = name;
        this.location = location;
        this.logoResId = logoResId;
        this.description = String.valueOf(Integer.parseInt(description));
    }

    public String getName() { return name; }
    public String getLocation() { return location; }
    public int getLogoResId() { return logoResId; }
    public String getDescription() { return description; }
}
