package com.example.week10;

public class Movie {

    private String title;
    private Integer year;
    private String genre;
    private String posterResource;

    public Movie(String title, Integer year, String genre, String posterResource) {
        if (title == null || title.isEmpty()) {
            this.title = "No Title";
        } else {
            this.title = title;
        }
        if (year == null || year > 2030) {
            this.year = null;
        } else {
            this.year = year;
        }
        if (genre == null || genre.isEmpty()) {
            this.genre = "No Genre";
        } else {
            this.genre = genre;
        }
        if (posterResource == null || posterResource.isEmpty()) {
            this.posterResource = "No Poster Resource";
        } else {
            this.posterResource = posterResource;
        }
    }


    //GETTERS

    public String getTitle() {
        return this.title;
    }
    public Integer getYear() {
        return year;
    }
    public String getGenre() {
        return genre;
    }
    public String getPosterResource() {
        return posterResource;
    }


    //SETTERS

    public void setTitle(String title) {
        if (title == null || title.isEmpty()) {
            this.title = "No Title";
        } else {
            this.title = title;
        }
    }
    public void setYear(Integer year) {
        if (year == null || year < 1888 || year > 2100) {
            this.year = null;
        } else {
            this.year = year;
        }
    }
    public void setGenre(String genre) {
        if (genre == null || genre.isEmpty()) {
            this.genre = "No Genre";
        } else {
            this.genre = genre;
        }
    }
    public void setPosterResource(String posterResource) {
        if (posterResource == null || posterResource.isEmpty()) {
            this.posterResource = "No Poster Resource";
        } else {
            this.posterResource = posterResource;
        }
    }
}