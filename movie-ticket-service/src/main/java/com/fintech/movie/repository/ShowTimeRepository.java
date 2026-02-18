package com.fintech.movie.repository;

import com.fintech.movie.entity.ShowTime;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ShowTimeRepository extends JpaRepository<ShowTime, Long> {
    List<ShowTime> findByMovieIdAndActiveTrue(Long movieId);
    List<ShowTime> findByTheaterIdAndActiveTrue(Long theaterId);
    List<ShowTime> findByMovieIdAndTheaterIdAndActiveTrue(Long movieId, Long theaterId);
}
