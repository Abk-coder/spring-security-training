package com.akd.springsecurity.entities;

import jakarta.persistence.*;

import java.util.Set;

@Entity
@Table(name = "authorities")
public class Authority {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    String  name;
    @ManyToMany(mappedBy = "authorities")
    private Set<User> users;

    public void setUsers(Set<User> users) {
        this.users = users;
    }
    public Set<User> getUsers() {
        return users;
    }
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
}
