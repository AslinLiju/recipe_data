package com.example.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class RecipiesModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String cuisine;
    private int prepTime;
    private int cookTime;
    private double rating;
    private int serves;

    public RecipiesModel() {
    }
    public Long getId() { 
        return id; 
    }
    public void setId(Long id) { 
        this.id = id; 
    }
    public String getTitle() { 
        return title; 
    }
    public void setTitle(String title) { 
        this.title = title; 
    }
    public String getCuisine() { 
        return cuisine; 
    }
    public void setCuisine(String cuisine) { 
        this.cuisine = cuisine; 
    }
    public int getPrepTime() { 
        return prepTime; 
    }
    public void setPrepTime(int prepTime) { 
        this.prepTime = prepTime; 
    }
    public int getCookTime() { 
        return cookTime; 
    }
    public void setCookTime(int cookTime) { 
        this.cookTime = cookTime; 
    }
    public double getRating() { 
        return rating; 
    }
    public void setRating(double rating) { 
        this.rating = rating; 
    }
    public int getServes() { 
        return serves; 
    }
    public void setServes(int serves) { 
        this.serves = serves; 
    }
}
