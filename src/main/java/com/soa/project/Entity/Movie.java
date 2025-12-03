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
    @Column (name = "poster", columnDefinition = "LONGBLOB")
    public byte[] poster;

    public Movie() {
    }

    public Movie(Integer id, String title, Date watchedDate, byte[] poster) {
        this.id = id;
        this.title= title;
        this.watchedDate = watchedDate;
        this.poster = poster;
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

    public byte[] getPoster() {
        return poster;
    }

    public void setPoster(byte[] poster) {
        this.poster = poster;
    }

}
