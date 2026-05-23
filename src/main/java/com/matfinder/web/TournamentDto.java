package com.matfinder.web;

import com.matfinder.domain.Tournament;

import java.time.Instant;
import java.util.Set;

public record TournamentDto(
    String id,
    String name,
    String organization,
    Instant startDate,
    Instant endDate,
    String venueName,
    String city,
    String region,
    String country,
    Double lat,
    Double lng,
    Boolean gi,
    String ruleset,
    Set<String> ageGroups,
    String priceText,
    String registrationUrl) {
  public static TournamentDto from(Tournament t) {
    Double lat = t.getLocation() != null ? t.getLocation().getY() : null;
    Double lng = t.getLocation() != null ? t.getLocation().getX() : null;
    return new TournamentDto(
        t.getId(), t.getName(), t.getOrganization(),
        t.getStartDate(), t.getEndDate(),
        t.getVenueName(), t.getCity(), t.getRegion(), t.getCountry(),
        lat, lng,
        t.getGi(), t.getRuleset(), t.getAgeGroups(),
        t.getPriceText(), t.getRegistrationUrl()

    );
  }

}
