package edu.elon.tymastrangelo.springbreak.controllers;

import edu.elon.tymastrangelo.springbreak.models.Location;
import edu.elon.tymastrangelo.springbreak.models.Region;
import edu.elon.tymastrangelo.springbreak.services.LocationService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

import static org.springframework.http.HttpStatus.NOT_FOUND;

@RestController
@RequestMapping("springbreak")
public class LocationController {

    @Autowired
    private LocationService locationService;

    private static final Logger logger = LoggerFactory.getLogger(LocationController.class);

    // optional sample route
    @GetMapping("/")
    public Location getExampleLocation() {
        Location newLocation = new Location();
        newLocation.setLocationName("San Francisco");
        newLocation.setPictureURL("https://www.tymastrangelo.com/");
        newLocation.setRegion(Region.US_WEST);
        return newLocation;
    }

    // 1) Create a Location
    @PostMapping("location")
    public Location createLocation(@RequestBody Location newLocation) {
        logger.info("New Location: {}", newLocation);
        return locationService.createLocation(newLocation);
    }

    // 2) Get All Locations
    @GetMapping("locations")
    public List<Location> getAllLocations() {
        return locationService.getAllLocations();
    }

    // 3) Get Single Location
    @GetMapping("location/{id}")
    public Location getSingleLocation(@PathVariable String id) {
        Location loc = locationService.getLocationById(id);
        if (loc == null) throw new ResponseStatusException(NOT_FOUND, "Location not found");
        return loc;
    }

    // 4) Get Locations By Region
    @GetMapping("locations/region/{region}")
    public List<Location> getLocationsByRegion(@PathVariable Region region) {
        return locationService.getLocationsByRegion(region);
    }

    // 5) Update a Location
    @PutMapping("location/{id}")
    public Location updateLocation(@PathVariable String id, @RequestBody Location updated) {
        Location result = locationService.updateLocation(id, updated);
        if (result == null) throw new ResponseStatusException(NOT_FOUND, "Location not found");
        return result;
    }
}