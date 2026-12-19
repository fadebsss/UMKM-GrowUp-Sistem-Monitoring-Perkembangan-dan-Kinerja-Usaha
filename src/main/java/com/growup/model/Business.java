package com.growup.model;
import jakarta.persistence.*;
@Entity public class Business {
@Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
@ManyToOne(optional=false) private User owner;
private String name,category,city,description;
public Business(){} public Business(User o,String n,String c,String city,String d){owner=o;name=n;category=c;this.city=city;description=d;}
public Long getId(){return id;} public User getOwner(){return owner;} public String getName(){return name;} public String getCategory(){return category;} public String getCity(){return city;} public String getDescription(){return description;}
}