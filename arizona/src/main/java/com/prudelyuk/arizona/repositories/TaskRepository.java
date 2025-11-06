package com.prudelyuk.arizona.repositories;

import com.prudelyuk.arizona.enteties.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository

public interface TaskRepository extends JpaRepository<Task, Long> {

}
