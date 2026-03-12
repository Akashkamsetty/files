package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.time.LocalDate;

/**
 * ClientDemo — demonstrates persistent object operations on the Project entity.
 *
 *  Operation I  : Insert a new record into the database.
 *  Operation II : View (retrieve) the record based on ID.
 */
public class ClientDemo {

    // ── Hibernate SessionFactory (singleton) ──────────────────────────────────
    private static final SessionFactory sessionFactory = buildSessionFactory();

    private static SessionFactory buildSessionFactory() {
        try {
            return new Configuration()
                    .configure("hibernate.cfg.xml")   // loads src/main/resources/hibernate.cfg.xml
                    .buildSessionFactory();
        } catch (Exception ex) {
            System.err.println("SessionFactory creation failed: " + ex.getMessage());
            throw new ExceptionInInitializerError(ex);
        }
    }

    // ── Operation I : Insert ──────────────────────────────────────────────────

    public static int insertProject(Project project) {
        Session session = sessionFactory.openSession();
        Transaction tx  = null;
        int generatedId = 0;

        try {
            tx = session.beginTransaction();

            generatedId = (int) session.save(project);   // persist the object

            tx.commit();
            System.out.println("\n[INSERT] Project saved successfully.");
            System.out.println("Generated ID : " + generatedId);

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            System.err.println("[INSERT] Error: " + e.getMessage());
        } finally {
            session.close();
        }

        return generatedId;
    }

    // ── Operation II : View by ID ─────────────────────────────────────────────

    public static Project viewProjectById(int id) {
        Session session = sessionFactory.openSession();
        Project project = null;

        try {
            project = session.get(Project.class, id);    // retrieve the persistent object

            if (project != null) {
                System.out.println("\n[VIEW] Project retrieved successfully:");
                System.out.println(project);
            } else {
                System.out.println("\n[VIEW] No project found with ID = " + id);
            }

        } catch (Exception e) {
            System.err.println("[VIEW] Error: " + e.getMessage());
        } finally {
            session.close();
        }

        return project;
    }

    // ── main ──────────────────────────────────────────────────────────────────

    public static void main(String[] args) {

        System.out.println("=== Maven Hibernate Project - fsadexam ===\n");

        // ── Operation I : Insert a new Project record ─────────────────────────
        Project newProject = new Project(
                "Smart Campus Portal",
                "A web-based portal for managing campus resources and student activities.",
                LocalDate.of(2026, 3, 12),
                "In Progress",
                5,
                150000.00
        );

        int savedId = insertProject(newProject);

        // ── Operation II : View the record by the generated ID ────────────────
        if (savedId > 0) {
            viewProjectById(savedId);
        }

        // Close the factory when done
        sessionFactory.close();
        System.out.println("\n=== Operations Completed ===");
    }
}
