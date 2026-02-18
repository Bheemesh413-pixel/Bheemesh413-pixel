package com.fintech.movie.repository;

import com.fintech.movie.entity.Theater;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TheaterRepository extends JpaRepository<Theater, Long> {
    List<Theater> findByActiveTrue();
    List<Theater> findByCityAndActiveTrue(String city);
}
