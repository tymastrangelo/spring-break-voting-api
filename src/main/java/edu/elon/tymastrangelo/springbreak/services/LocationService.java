package edu.elon.tymastrangelo.springbreak.services;

import edu.elon.tymastrangelo.springbreak.models.Location;
import edu.elon.tymastrangelo.springbreak.models.Region;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class LocationService {
    private final List<Location> locationList = new ArrayList<>();

    public Location createLocation(Location newLocation) {
        newLocation.setId(UUID.randomUUID().toString());
        locationList.add(newLocation);
        return newLocation;
    }

    public List<Location> getAllLocations() {
        return locationList;
    }

    public Location getLocationById(String id) {
        return locationList.stream()
                .filter(l -> l.getId() != null && l.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public List<Location> getLocationsByRegion(Region region) {
        return locationList.stream()
                .filter(l -> l.getRegion() == region)
                .collect(Collectors.toList());
    }

    public Location updateLocation(String id, Location updated) {
        Location existing = getLocationById(id);
        if (existing == null) return null;

        // keep id same
        existing.setLocationName(updated.getLocationName());
        existing.setPictureURL(updated.getPictureURL());
        existing.setRegion(updated.getRegion());
        return existing;
    }
}