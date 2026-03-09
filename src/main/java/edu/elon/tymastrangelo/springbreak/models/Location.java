package edu.elon.tymastrangelo.springbreak.models;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Location {
    private String id;
    private String locationName;
    private String pictureURL;
    private Region region;

    public Location(String location, String url) {
        id = UUID.randomUUID().toString();
        locationName = location;
        pictureURL = url;
    }
}