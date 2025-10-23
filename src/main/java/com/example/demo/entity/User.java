package com.example.demo.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "users") // ✅ 예약어 회피
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;

    // Lombok 제거했으면 아래 게터/세터 직접 작성
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}
