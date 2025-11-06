package com.prudelyuk.arizona.enteties;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Setter;

@Entity
@Table(name="Task")
public class Task {
    @Setter
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String Tasks;
    @Setter
    private String Description;

    @Setter
    @ManyToOne
    @JsonBackReference

    @JsonIgnore
    @JoinColumn(name = "user_id")
    private User user;
    protected Task() {}
    public Task(Long id, String Tasks, String description, User user) {
        this.id = id;
        this.Tasks = Tasks;
        this.Description = description;
        this.user = user;
    }

    public Long getId() {
        return this.id;
    }

    public String getTasks() {
        return this.Tasks;
    }

    public void setTasks(String tasks) {
        this.Tasks = Tasks;
    }

    public String getDescription() {
        return this.Description;
    }

    public User getUser() {
        return user;
    }

}