package com.prudelyuk.arizona.enteties;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Entity
@Table(name="Task")
public class Task {
    @Setter
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String tasks;
    @Setter
    private String description;

    @Setter
    @ManyToOne
    @JsonBackReference

    @JsonIgnore
    @JoinColumn(name = "user_id")
    private User user;
    protected Task() {}
    public Task(Long id, String Tasks, String description, User user) {
        this.id = id;
        this.tasks = Tasks;
        this.description = description;
        this.user = user;
    }

    public void setTasks(String tasks) {
        this.tasks = tasks;
    }

}