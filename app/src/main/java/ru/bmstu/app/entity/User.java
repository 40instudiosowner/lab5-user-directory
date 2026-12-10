package ru.bmstu.app.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;

@Entity
@Table(name = "directory_users", uniqueConstraints = {
    @UniqueConstraint(name = "uq_directory_username", columnNames = "username"),
    @UniqueConstraint(name = "uq_directory_email", columnNames = "email")
})
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Getter
    private Long id;
    @Column(nullable = false, length = 60)
    @Getter
    private String firstname;
    @Column(nullable = false, length = 60)
    @Getter
    private String lastname;
    @Column(nullable = false, length = 32, updatable = false)
    @Getter
    private String username;
    @Column(nullable = false, length = 254)
    @Getter
    private String email;
    @Column(nullable = false, length = 300)
    @Getter
    private String bio;
    @Column(name = "password_hash", nullable = false, length = 60)
    private String passwordHash;

    protected User() {}

    public User(String firstname, String lastname, String username, String email,
                String bio, String passwordHash) {
        this.firstname = firstname;
        this.lastname = lastname;
        this.username = username;
        this.email = email;
        this.bio = bio;
        this.passwordHash = passwordHash;
    }
}
