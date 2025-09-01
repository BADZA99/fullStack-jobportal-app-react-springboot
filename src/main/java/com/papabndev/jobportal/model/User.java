package com.papabndev.jobportal.model;

import jakarta.persistence.*;


@Entity
@Table(name = "users")
public class User {

    // id,name,email,password,
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String name;
    @Column(nullable = false, unique = true)
    private String email;
    @Column(nullable = true) // ? on met nullable a true car si l'utilisateur s'inscrit par google il n'aura pas de mot de passe
    private String password;
    // ! ceci est pour l'authentification par google ou local (c'est a dire par email et mot de passe)
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AuthProvider authProvider;
    public enum AuthProvider {
        LOCAL,
        GOOGLE,
    }
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;
    public enum Role {
        APPLICANT,
        ADMIN,
    }

    // constructeur sans argument

    public User() {
    }

    // CONSTRUCTEUR POUR LES USERS QUI S'INSCRIVENT PAR GOOGLE
    public User(String name, String email,String password, AuthProvider provider, Role role) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.authProvider = provider;
        this.role = role;
    }

    // CONSTRUCTEUR POUR LES USERS QUI S'INSCRIVENT PAR EMAIL ET MOT DE PASSE
    public User(String name, String email, AuthProvider provider, Role role)
    {
        this.name = name;
        this.email = email;
        this.password = null; // le mot de passe sera null car l'utilisateur s'inscrit par google
        this.authProvider = provider;
        this.role = role;
    }

    // getters and setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public AuthProvider getAuthProvider() {
        return authProvider;
    }

    public void setAuthProvider(AuthProvider authProvider) {
        this.authProvider = authProvider;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    



    
}
