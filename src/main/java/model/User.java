package model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "users")   // table name in PostgreSQL
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(unique = true, nullable = false)
    private String email;

    private String password;

    @Enumerated(EnumType.STRING)
    private Role role;  // ADMIN or USER
}
