package com.matfinder.repository;

import com.matfinder.domain.Tournament;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface TournamentRepository extends MongoRepository<Tournament, String> {

  List<Tournament> findByActiveTrue();

  Optional<Tournament> findBySourceUrl(String sourceUrl);
};
