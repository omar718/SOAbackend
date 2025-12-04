package com.soa.project.Entity;

import jakarta.persistence.*;

import java.util.*;
@Entity
@Table(name = "Movies")
public class Movie {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Integer id;
    @Column(name = "title")
    public String title;
    @Column(name = "watchedDate")
    public Date watchedDate;
    @Lob
    @Column (name = "poster")
    public String posterPath;

    public Movie() {
    }

    public Movie(Integer id, String title, Date watchedDate, String posterPath) {
        this.id = id;
        this.title= title;
        this.watchedDate = watchedDate;
        this.posterPath = posterPath;
    }

    public int getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Date getWatchedDate() {
        return watchedDate;
    }

    public void setWatchedDate(Date watchedDate) {
        this.watchedDate = watchedDate;
    }

    public String getPosterPath() {
        return posterPath;
    }

    public void setPosterPath(String posterPath) {
        this.posterPath = posterPath;
    }

}
