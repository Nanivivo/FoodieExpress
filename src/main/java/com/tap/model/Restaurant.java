package com.tap.model;

public class Restaurant {

    private int restaurantId;
    private String name;
    private int adminId;
    private String cuisineType;
    private double rating;
    private int estimatedTimeOfArrival; 
    private String imageUrl;
    private boolean isAvailable;

   
    public Restaurant() {
    }

   
    public Restaurant(int restaurantId, String name, int adminId, String cuisineType,
                      double rating, int estimatedTimeOfArrival, String imageUrl, boolean isAvailable) {
        this.restaurantId = restaurantId;
        this.name = name;
        this.adminId = adminId;
        this.cuisineType = cuisineType;
        this.rating = rating;
        this.estimatedTimeOfArrival = estimatedTimeOfArrival;
        this.imageUrl = imageUrl;
        this.isAvailable = isAvailable;
    }
    public Restaurant( String name,  String cuisineType,
            double rating, int estimatedTimeOfArrival, String imageUrl, boolean isAvailable) {

          this.name = name;
          this.cuisineType = cuisineType;
          this.rating = rating;
          this.estimatedTimeOfArrival = estimatedTimeOfArrival;
          this.imageUrl = imageUrl;
          this.isAvailable = isAvailable;
    }

    
    public int getRestaurantId() {
        return restaurantId;
    }

    public void setRestaurantId(int restaurantId) {
        this.restaurantId = restaurantId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAdminId() {
        return adminId;
    }

    public void setAdminId(int adminId) {
        this.adminId = adminId;
    }

    public String getCuisineType() {
        return cuisineType;
    }

    public void setCuisineType(String cuisineType) {
        this.cuisineType = cuisineType;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public int getEstimatedTimeOfArrival() {
        return estimatedTimeOfArrival;
    }

    public void setEstimatedTimeOfArrival(int estimatedTimeOfArrival) {
        this.estimatedTimeOfArrival = estimatedTimeOfArrival;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    
    @Override
    public String toString() {
        return "Restaurant [restaurantId=" + restaurantId +
               ", name=" + name +
               ", adminId=" + adminId +
               ", cuisineType=" + cuisineType +
               ", rating=" + rating +
               ", estimatedTimeOfArrival=" + estimatedTimeOfArrival +
               ", imageUrl=" + imageUrl +
               ", isAvailable=" + isAvailable + "]";
    }
}
