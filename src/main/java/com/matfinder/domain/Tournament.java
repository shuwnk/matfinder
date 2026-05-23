package com.matfinder.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.geo.GeoJsonPoint;
import org.springframework.data.mongodb.core.index.GeoSpatialIndexed;
import org.springframework.data.mongodb.core.index.GeoSpatialIndexType;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;
import java.util.Set;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document("tournaments")
public class Tournament {

  @Id
  private String id;

  // Identity / dedup
  private String sourceName; // Grappriln-Industries , NAGA
  @Indexed(unique = true)
  private String sourceUrl; // canonicalurl - the dedup key
  private String externalId;

  // Core Info
  private String name;
  private String organization;
  private Instant startDate;
  private Instant endDate; // nullable
  private Instant registrationDeadline; // nullable

  // Location
  private String venueName;
  private String addressText;
  private String city;
  private String region;
  private String country;
  @GeoSpatialIndexed(type = GeoSpatialIndexType.GEO_2DSPHERE)
  private GeoJsonPoint location; // [lng,lat] - null until geocoded

  // Detail
  private Boolean gi; // true=gi, false=no-gi, null=both/unknown
  private String ruleset;
  private Set<String> ageGroups;
  private String priceText;
  private String registrationUrl;

  // Bookkeeping
  private Instant firstSeen;
  private Instant lastScraped;
  private boolean active;
}
