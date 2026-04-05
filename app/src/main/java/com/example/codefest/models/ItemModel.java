package com.example.codefest.models;

public class ItemModel {
    private int item_id;
    private String name;
    private String description;
    private String image;
    private String status;
    private int created_by;
    private String date_created;

    public ItemModel(int item_id, String name, String description, String image,
                     String status, int created_by, String date_created) {
        this.item_id = item_id;
        this.name = name;
        this.description = description;
        this.image = image;
        this.status = status;
        this.created_by = created_by;
        this.date_created = date_created;
    }

    public int getItem_id() { return item_id; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public String getImage() { return image; }
    public String getStatus() { return status; }
    public int getCreated_by() { return created_by; }
    public String getDate_created() { return date_created; }
}
