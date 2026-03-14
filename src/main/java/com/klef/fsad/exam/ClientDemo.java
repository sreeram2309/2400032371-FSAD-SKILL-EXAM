package com.klef.fsad.exam;

import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.time.LocalDate;
import java.util.List;

/**
 * ClientDemo – Demonstrates Hibernate HQL operations on the Movie entity.
 *
 * Operations covered
 * ──────────────────
 *  I.  Insert records using a persistent object (session.save).
 *  II. Update Name and Status by ID using HQL with positional parameters.
 *
 * Package  : com.klef.fsad.exam
 * Database : fsadexam
 */
public class ClientDemo {

    // ─────────────── Shared SessionFactory (heavyweight – build once) ───────────────
    private static final SessionFactory SESSION_FACTORY = buildSessionFactory();

    private static SessionFactory buildSessionFactory() {
        try {
            return new Configuration()
                    .configure("hibernate.cfg.xml")   // loads src/main/resources/hibernate.cfg.xml
                    .buildSessionFactory();
        } catch (Exception e) {
            System.err.println("SessionFactory creation failed: " + e.getMessage());
            throw new ExceptionInInitializerError(e);
        }
    }

    // ════════════════════════════════════════════════════════════════
    //  I.  INSERT – persist Movie objects using session.save()
    // ════════════════════════════════════════════════════════════════

    /**
     * Inserts a single Movie record into the database as a persistent object.
     *
     * @param movie the Movie instance to persist
     * @return the auto-generated primary key assigned by the database
     */
    public static int insertMovie(Movie movie) {
        Session     session = null;
        Transaction tx      = null;
        int generatedId     = 0;

        try {
            session     = SESSION_FACTORY.openSession();
            tx          = session.beginTransaction();

            generatedId = (int) session.save(movie);   // persistent object insert

            tx.commit();
            System.out.println("  [INSERT] Movie saved successfully with ID: " + generatedId);

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            System.err.println("  [INSERT ERROR] " + e.getMessage());
        } finally {
            if (session != null) session.close();
        }

        return generatedId;
    }

    /**
     * Inserts all sample movies to seed the database for demonstration.
     */
    public static void insertSampleMovies() {
        System.out.println("\n╔══════════════════════════════════════════════╗");
        System.out.println("║   I.  INSERT RECORDS (Persistent Object)     ║");
        System.out.println("╚══════════════════════════════════════════════╝");

        Movie[] movies = {
            new Movie("RRR",
                      LocalDate.of(2022, 3, 25),
                      "Released",
                      "Action/Drama",
                      "S. S. Rajamouli",
                      "Telugu",
                      8.0),

            new Movie("Baahubali: The Beginning",
                      LocalDate.of(2015, 7, 10),
                      "Released",
                      "Epic/Action",
                      "S. S. Rajamouli",
                      "Telugu",
                      8.1),

            new Movie("Kalki 2898-AD",
                      LocalDate.of(2024, 6, 27),
                      "Released",
                      "Sci-Fi/Action",
                      "Nag Ashwin",
                      "Telugu",
                      6.8),

            new Movie("Devara",
                      LocalDate.of(2024, 9, 27),
                      "Released",
                      "Action/Thriller",
                      "Koratala Siva",
                      "Telugu",
                      5.9),

            new Movie("Pushpa 2: The Rule",
                      LocalDate.of(2024, 12, 5),
                      "Released",
                      "Action/Crime",
                      "Sukumar",
                      "Telugu",
                      7.6)
        };

        for (Movie m : movies) {
            insertMovie(m);
        }
    }

    // ════════════════════════════════════════════════════════════════
    //  II.  UPDATE – Name and Status by ID using HQL positional params
    // ════════════════════════════════════════════════════════════════

    /**
     * Updates the Name and Status of a Movie identified by its ID.
     * Uses HQL with positional parameters (?1, ?2, ?3).
     *
     * HQL used:
     *   UPDATE Movie SET name = ?1, status = ?2 WHERE id = ?3
     *
     * @param id        the ID of the Movie to update
     * @param newName   the new movie name
     * @param newStatus the new status value
     */
    public static void updateMovieNameAndStatus(int id, String newName, String newStatus) {
        Session     session = null;
        Transaction tx      = null;

        try {
            session = SESSION_FACTORY.openSession();
            tx      = session.beginTransaction();

            // ── HQL UPDATE with positional parameters ──
            String hql = "UPDATE Movie SET name = ?1, status = ?2 WHERE id = ?3";

            @SuppressWarnings("deprecation")
            Query query = session.createQuery(hql);
            query.setParameter(1, newName);    // positional param ?1
            query.setParameter(2, newStatus);  // positional param ?2
            query.setParameter(3, id);         // positional param ?3

            int rowsAffected = query.executeUpdate();

            tx.commit();

            if (rowsAffected > 0) {
                System.out.println("  [UPDATE] Movie ID " + id
                        + " updated → Name: \"" + newName
                        + "\", Status: \"" + newStatus + "\"");
            } else {
                System.out.println("  [UPDATE] No Movie found with ID: " + id);
            }

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            System.err.println("  [UPDATE ERROR] " + e.getMessage());
        } finally {
            if (session != null) session.close();
        }
    }

    // ════════════════════════════════════════════════════════════════
    //  UTILITY – Fetch and display all Movie records via HQL SELECT
    // ════════════════════════════════════════════════════════════════

    /**
     * Retrieves all Movie records from the database using a HQL SELECT query
     * and prints them in a formatted table.
     */
    @SuppressWarnings({"deprecation", "unchecked"})
    public static void displayAllMovies(String heading) {
        System.out.println("\n── " + heading + " ──────────────────────────────────");

        Session session = null;
        try {
            session = SESSION_FACTORY.openSession();

            String hql = "FROM Movie ORDER BY id";
            List<Movie> movies = session.createQuery(hql).list();

            if (movies.isEmpty()) {
                System.out.println("  (No records found)");
                return;
            }

            // Header row
            System.out.printf("  %-4s  %-30s  %-12s  %-16s  %-12s  %-6s%n",
                    "ID", "Name", "Date", "Status", "Language", "Rating");
            System.out.println("  " + "─".repeat(90));

            for (Movie m : movies) {
                System.out.printf("  %-4d  %-30s  %-12s  %-16s  %-12s  %-6.1f%n",
                        m.getId(),
                        m.getName(),
                        m.getDate(),
                        m.getStatus(),
                        m.getLanguage(),
                        m.getRating());
            }

        } catch (Exception e) {
            System.err.println("  [FETCH ERROR] " + e.getMessage());
        } finally {
            if (session != null) session.close();
        }
    }

    // ════════════════════════════════════════════════════════════════
    //  MAIN – Entry point
    // ════════════════════════════════════════════════════════════════

    public static void main(String[] args) {

        System.out.println("╔═════════════════════════════════════════════════════╗");
        System.out.println("║   Hibernate HQL Demo – Movie Entity (fsadexam DB)   ║");
        System.out.println("╚═════════════════════════════════════════════════════╝");

        // ── I. Insert records using persistent objects ──
        insertSampleMovies();
        displayAllMovies("AFTER INSERT");

        // ── II. Update Name and Status by ID using HQL positional params ──
        System.out.println("\n╔══════════════════════════════════════════════════════════════╗");
        System.out.println("║   II.  UPDATE Name & Status via HQL Positional Parameters    ║");
        System.out.println("╚══════════════════════════════════════════════════════════════╝");

        // Update ID 1 – change name and status
        updateMovieNameAndStatus(1, "RRR (Re-Release)", "Re-Released");

        // Update ID 3 – change status to "Blockbuster"
        updateMovieNameAndStatus(3, "Kalki 2898-AD (Director's Cut)", "Blockbuster");

        // Update ID 5 – mark as Blockbuster
        updateMovieNameAndStatus(5, "Pushpa 2: The Rule", "Blockbuster");

        displayAllMovies("AFTER UPDATE");

        // ── Cleanup ──
        SESSION_FACTORY.close();
        System.out.println("\n[INFO] SessionFactory closed. Demo complete.");
    }
}
