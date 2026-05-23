package com.matfinder.config;

import com.matfinder.domain.Tournament;
import com.matfinder.repository.TournamentRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.data.mongodb.core.geo.GeoJsonPoint;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.Set;

@Component
public class DataSeeder implements CommandLineRunner {

  private final TournamentRepository repository;

  public DataSeeder(TournamentRepository repository) {
    this.repository = repository;
  }

  @Override
  public void run(String... args) {
    if (repository.count() > 0)
      return; // already seeded

    repository.save(Tournament.builder()
        .sourceName("GRAPPLING_INDUSTRIES")
        .sourceUrl("https://grapplingindustries.com/events/boston-summer-2026")
        .name("Grappling Industries Boston")
        .organization("Grappling Industries")
        .startDate(Instant.parse("2026-07-18T09:00:00Z"))
        .venueName("Reggie Lewis Center")
        .addressText("1350 Tremont St, Boston, MA")
        .city("Boston").region("MA").country("US")
        .location(new GeoJsonPoint(-71.0892, 42.3340)) // lng, lat
        .gi(null).ruleset("Grappling Industries")
        .ageGroups(Set.of("Adult", "Kids"))
        .priceText("$80 early bird")
        .registrationUrl("https://grapplingindustries.com/events/boston-summer-2026")
        .firstSeen(Instant.now()).lastScraped(Instant.now())
        .active(true)
        .build());

    repository.save(Tournament.builder()
        .sourceName("NAGA")
        .sourceUrl("https://nagafighter.com/events/new-england-2026")
        .name("NAGA New England Championship")
        .organization("NAGA")
        .startDate(Instant.parse("2026-08-15T08:30:00Z"))
        .venueName("DCU Center")
        .addressText("50 Foster St, Worcester, MA")
        .city("Worcester").region("MA").country("US")
        .location(new GeoJsonPoint(-71.8023, 42.2626))
        .gi(true).ruleset("NAGA")
        .ageGroups(Set.of("Adult", "Teen", "Kids"))
        .priceText("$95")
        .registrationUrl("https://nagafighter.com/events/new-england-2026")
        .firstSeen(Instant.now()).lastScraped(Instant.now())
        .active(true)
        .build());

    repository.save(Tournament.builder()
        .sourceName("GRAPPLING_INDUSTRIES")
        .sourceUrl("https://grapplingindustries.com/events/montreal-fall-2026")
        .name("Grappling Industries Montreal")
        .organization("Grappling Industries")
        .startDate(Instant.parse("2026-09-26T09:00:00Z"))
        .venueName("Complexe Sportif Claude-Robillard")
        .addressText("1000 Émile-Journault Ave, Montreal, QC")
        .city("Montreal").region("QC").country("CA")
        .location(new GeoJsonPoint(-73.6510, 45.5610))
        .gi(false).ruleset("Grappling Industries")
        .ageGroups(Set.of("Adult"))
        .priceText("$90 CAD")
        .registrationUrl("https://grapplingindustries.com/events/montreal-fall-2026")
        .firstSeen(Instant.now()).lastScraped(Instant.now())
        .active(true)
        .build());

    System.out.println(">>> Seeded " + repository.count() + " tournaments");
  }
}
