package com.richmond.communityconnect.model;

public abstract class CommunityItem {
    //common field or refence data for all community items
    private long id;
    private String title;
    private String description;

    //constructor for initializing a community item
    public CommunityItem(long id, String title, String description){
        this.id = id;
        this.title=title;
        this.description=description;
    }

    //getter methods to access private fields
    public long getId(){

        return id;
    }
    public String getTitle(){
        return title;
    }
    public String getDescription(){
        return description;
    }

    //Setter methods helps edit/change the values of the community items
    public void setTitle(String title){
        this.title=title;
    }

    //Setter methods helps edit/change the values of the community items
    public void setDescription(String description){
        this.description=description;
    }

}
