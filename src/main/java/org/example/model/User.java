package org.example.model;

import jakarta.persistence.*;
import lombok.*;

import java.sql.Date;
import java.time.LocalDate;
import java.util.UUID;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    private String name;
    private String email;
    @Column(name="password", nullable = false)
    private String passwordHash;
    @Enumerated(EnumType.STRING)
    private Role role;
    private UUID committee_id;
    private boolean active;
    @Column(name="created_at", nullable = false)
    private Date createdAt;
    @Column(name="update_at")
    private Date updatedAt;

    public User(String name, String email, String password, Role role, UUID committee_id) {
        this.name = name;
        this.email = email;
        this.passwordHash = password;
        this.role = role;
        this.committee_id = committee_id;
        this.active = true;
        this.createdAt = Date.valueOf(LocalDate.now());
        this.updatedAt = createdAt;
    }

    @Override
    public String toString() {
        return "User => {" +
                "id: "+id+
                ", name: "+name+
                ", email: "+email+
                ", hasPassword: "+(passwordHash != null && !passwordHash.isEmpty())+
                ", role: "+role+
                ", committee_id: "+committee_id+
                ", active: "+active+
                ", createdAt: "+createdAt+
                ", updateAt: "+updatedAt+
                "}";
    }

    public void setHashedPassword(String newHashedPassword) {
        this.passwordHash = newHashedPassword;
    }

    public void setUpdateAt(Date date) {
        updatedAt = date;
    }

    public record UserDTO(String username, Role role, boolean active){}

    public String getPassword() {return passwordHash;}
}
