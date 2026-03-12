package com.klef.fsad.exam;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "project")
public class Project {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @Column(name = "description", length = 500)
    private String description;

    @Column(name = "date")
    private LocalDate date;

    @Column(name = "status", length = 50)
    private String status;

    @Column(name = "team_size")
    private int teamSize;

    @Column(name = "budget")
    private double budget;

    // ── Constructors ──────────────────────────────────────────────────────────

    public Project() {
    }

    public Project(String name, String description, LocalDate date,
                   String status, int teamSize, double budget) {
        this.name        = name;
        this.description = description;
        this.date        = date;
        this.status      = status;
        this.teamSize    = teamSize;
        this.budget      = budget;
    }

    // ── Getters & Setters ─────────────────────────────────────────────────────

    public int getId()                    { return id; }
    public void setId(int id)             { this.id = id; }

    public String getName()               { return name; }
    public void setName(String name)      { this.name = name; }

    public String getDescription()                    { return description; }
    public void setDescription(String description)    { this.description = description; }

    public LocalDate getDate()            { return date; }
    public void setDate(LocalDate date)   { this.date = date; }

    public String getStatus()             { return status; }
    public void setStatus(String status)  { this.status = status; }

    public int getTeamSize()                  { return teamSize; }
    public void setTeamSize(int teamSize)      { this.teamSize = teamSize; }

    public double getBudget()               { return budget; }
    public void setBudget(double budget)    { this.budget = budget; }

    // ── toString ──────────────────────────────────────────────────────────────

    @Override
    public String toString() {
        return "Project {"
                + "\n  ID          = " + id
                + "\n  Name        = " + name
                + "\n  Description = " + description
                + "\n  Date        = " + date
                + "\n  Status      = " + status
                + "\n  Team Size   = " + teamSize
                + "\n  Budget      = " + budget
                + "\n}";
    }
}
