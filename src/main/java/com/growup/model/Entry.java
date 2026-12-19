package com.growup.model;
import jakarta.persistence.*; import java.time.LocalDate;
@Entity public class Entry {
@Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
@ManyToOne(optional=false) private Business business;
private String type,title,notes; private double amount; private LocalDate entryDate;
public Entry(){} public Entry(Business b,String t,String title,double a,LocalDate d,String n){business=b;type=t;this.title=title;amount=a;entryDate=d;notes=n;}
public Long getId(){return id;} public Business getBusiness(){return business;} public String getType(){return type;} public String getTitle(){return title;} public double getAmount(){return amount;} public LocalDate getEntryDate(){return entryDate;} public String getNotes(){return notes;}
}