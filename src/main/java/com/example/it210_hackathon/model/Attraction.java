package com.example.it210_hackathon.model;
import jakarta.validation.constraints.*;
public class Attraction {
    private Long id;

    @NotBlank(message = "Ten khong duoc de trong")
    @Size(min = 10, max = 200)
    private String name;

    @NotBlank(message = "Dia chi khong duoc de trong")
    private String location;

    private String description;

    @Min(1)
    @Max(5)
    private Double rating;

    private String coverImage;

    public Attraction() {
    }
    public Attraction(String name, String location, String description, Double rating, String coverImage) {
        this.name = name;
        this.location = location;
        this.description = description;
        this.rating = rating;
        this.coverImage = coverImage;
    }
    public String getCoverImage() {
        return coverImage;
    }

    public void setCoverImage(String coverImage) {
        this.coverImage = coverImage;
    }

    public Double getRating() {
        return rating;
    }

    public void setRating(Double rating) {
        this.rating = rating;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}
