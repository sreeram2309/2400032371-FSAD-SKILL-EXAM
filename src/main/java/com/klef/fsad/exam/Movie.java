package com.klef.fsad.exam;

import javax.persistence.*;
import java.time.LocalDate;

/**
 * Movie Entity Class
 * Mapped to the 'movie' table in the 'fsadexam' database.
 *
 * Package  : com.klef.fsad.exam
 * Database : fsadexam
 */
@Entity
@Table(name = "movie")
public class Movie {

    // ─────────────────────────── Fields ───────────────────────────

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "movie_id")
    private int id;

    @Column(name = "movie_name", nullable = false, length = 150)
    private String name;

    @Column(name = "release_date")
    private LocalDate date;

    @Column(name = "status", length = 50)
    private String status;           // e.g. "Released", "Upcoming", "In Production"

    @Column(name = "genre", length = 100)
    private String genre;

    @Column(name = "director", length = 100)
    private String director;

    @Column(name = "language", length = 50)
    private String language;

    @Column(name = "rating")
    private double rating;           // IMDb-style rating out of 10

    // ─────────────────────────── Constructors ───────────────────────────

    /** Default no-arg constructor required by Hibernate. */
    public Movie() {}

    /** Convenience constructor for creating a fully populated Movie object. */
    public Movie(String name, LocalDate date, String status,
                 String genre, String director, String language, double rating) {
        this.name     = name;
        this.date     = date;
        this.status   = status;
        this.genre    = genre;
        this.director = director;
        this.language = language;
        this.rating   = rating;
    }

    // ─────────────────────────── Getters & Setters ───────────────────────────

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    // ─────────────────────────── toString ───────────────────────────

    @Override
    public String toString() {
        return "Movie{"
                + "id="        + id
                + ", name='"   + name     + '\''
                + ", date="    + date
                + ", status='" + status   + '\''
                + ", genre='"  + genre    + '\''
                + ", director='" + director + '\''
                + ", language='" + language + '\''
                + ", rating="  + rating
                + '}';
    }
}
