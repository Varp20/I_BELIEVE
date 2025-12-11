package com.prudelyuk.arizona.enteties;


import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Setter
@Getter
@Entity
@Table(name="Users")
public class User {
    private  String email;
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String name;
    
    @JsonIgnore
    private String password;
    private String avatar;
    private boolean completed;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    @JsonManagedReference
    private List<Task> tasks = new ArrayList<>();
    public User() {}

public User(Long id, String name, String password, List<Task> tasks, String avatar, boolean completed) {
    this.id = id;
    this.name = name;
    this.email=email;
    this.password = password;
    this.tasks = tasks;
    this.avatar = avatar;
    this.completed = completed;
}

    public void setEmail(String email) {

    }

}



