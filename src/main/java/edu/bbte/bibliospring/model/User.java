package edu.bbte.bibliospring.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity
@Getter
@Setter
@ToString(callSuper = true)
@Table(name = "users")
public class User extends BaseEntity {
    @Column(name = "username", nullable = false, length = 25, unique = true)
    private String username;
    @Column(name = "password", nullable = false, length = 64)
    private String password;
}

