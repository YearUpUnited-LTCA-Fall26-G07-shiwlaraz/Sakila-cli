package com.pluralsight.models;

public class Film {
    private int flimId;
    private String title;
    private String description;
    private int length;
    private String rating;

    public Film(int flimId, String title, String description, int length, String rating) {
        this.flimId = flimId;
        this.title = title;
        this.description = description;
        this.length = length;
        this.rating = rating;
    }

    public int getFlimId() {
        return flimId;
    }

    public void setFlimId(int flimId) {
        this.flimId = flimId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getLength() {
        return length;
    }

    public void setLength(int length) {
        this.length = length;
    }

    public String getRating() {
        return rating;
    }

    public void setRating(String rating) {
        this.rating = rating;
    }

    @Override
    public String toString() {
        return "Film{" +
                "flimId=" + flimId +
                ", title='" + title + '\'' +
                ", description='" + description + '\'' +
                ", length=" + length +
                ", rating='" + rating + '\'' +
                '}';
    }
}
