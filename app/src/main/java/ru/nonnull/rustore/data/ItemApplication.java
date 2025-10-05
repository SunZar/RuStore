package ru.nonnull.rustore.data;

public class ItemApplication {
    private String name;
    private String image;
    private String description;
    private int stars;

    public ItemApplication(String name, String image, String description, int stars) {
        this.name = name;
        this.image = image;
        this.description = description;
        this.stars = stars;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String  description) {
        this.description = description;
    }

    public int getStars() {
        return stars;
    }

    public void setStars(int stars) {
        this.stars = stars;
    }
}
