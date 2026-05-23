package com.matfinder.web;

import com.matfinder.repository.TournamentRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/tournaments")
public class TournamentController {

  private final TournamentRepository repository;

  public TournamentController(TournamentRepository repository) {
    this.repository = repository;
  }

  @GetMapping
  public List<TournamentDto> all() {
    return repository.findByActiveTrue()
        .stream()
        .map(TournamentDto::from)
        .toList();
  }
}
