package com.richmond.communityconnect.model;

public class Contact extends CommunityItem{

    //contact class specific fields
    private String contactName;
    private String phoneNumber;
    private String email;
    private String address;


    //constructor with inherited fields as argument. Super passes the inherited fields to the parent constructor
    public Contact(long id, String title, String description, String contactName, String phoneNumber, String email, String address) {
        super(id, title, description);

        this.contactName = contactName;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.address = address;
    }

    //getter for specific class fields
    public String getContactName(){
        return contactName;
    }

    public String getPhoneNumber(){
        return phoneNumber;
    }

    public String getEmail(){
        return email;
    }

    public String getAddress(){
        return address;
    }

    /// Returns the contact details in a readable format
    @Override
    public String toString() {
        return "ID: " + getId()
                + "\nTitle: " + getTitle()
                + "\nDescription: " + getDescription()
                + "\nName: " + contactName
                + "\nPhone: " + phoneNumber
                + "\nEmail: " + email
                + "\nAddress: " + address;
    }
}
