package com.papabndev.jobportal.model;

import jakarta.persistence.*;
// application est une table qui va faire le lien entre les users et les jobs
// un user peut postuler a plusieurs jobs et un job peut avoir plusieurs candidats

@Entity
@Table(name = "applications")
public class Application {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // manytoone car un user peut postuler a plusieurs jobs
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne
    @JoinColumn(name = "job_id", nullable = false)
    private Job job;

   

    // Constructors, getters, and setters

    public Application() {
    }

    public Application(User user, Job job) {
        this.user = user;
        this.job = job;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Job getJob() {
        return job;
    }

    public void setJob(Job job) {
        this.job = job;
    }

 
}
