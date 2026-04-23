package display.demo;

import java.util.List;

public class Student {
    // Private fields - encapsulation
    private String name;
    private String major;
    private String bio;
    private String email;
    private int year;
    private List<String> skills;

    // Constructor
    public Student(String name, String major, String bio, String email, int year, List<String> skills) {
        this.name = name;
        this.major = major;
        this.bio = bio;
        this.email = email;
        this.year = year;
        this.skills = skills;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    public String getBio() {
        return bio;
    }

    public void setBio(String bio) {
        this.bio = bio;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public List<String> getSkills() {
        return skills;
    }

    public void setSkills(List<String> skills) {
        this.skills = skills;
    }
    public boolean isUpperDivision() {
        return year >= 3;
    }

    public String getGreeting() {
        return "Hi, I'm " + name + "!";
    }
}