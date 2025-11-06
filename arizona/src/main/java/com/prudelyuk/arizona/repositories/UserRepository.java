package com.prudelyuk.arizona.repositories;

import com.prudelyuk.arizona.enteties.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository

public interface UserRepository extends JpaRepository<User, Long> {

}
