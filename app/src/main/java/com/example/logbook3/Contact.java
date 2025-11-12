package com.example.logbook3;

public class Contact {
    private int id;
    private String name;
    private String dob;
    private String email;
    private int avatar;

    public Contact(int id, String name, String dob, String email, int avatar) {
        this.id = id;
        this.name = name;
        this.dob = dob;
        this.email = email;
        this.avatar = avatar;
    }

    public Contact(String name, String dob, String email, int avatar) {
        this.name = name;
        this.dob = dob;
        this.email = email;
        this.avatar = avatar;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getDob() { return dob; }
    public String getEmail() { return email; }
    public int getAvatar() { return avatar; }

    public void setId(int id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setDob(String dob) { this.dob = dob; }
    public void setEmail(String email) { this.email = email; }
    public void setAvatar(int avatar) { this.avatar = avatar; }
}
