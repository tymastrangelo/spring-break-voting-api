package edu.elon.tymastrangelo.springbreak.controllers;

import edu.elon.tymastrangelo.springbreak.models.Location;
import edu.elon.tymastrangelo.springbreak.models.Person;
import edu.elon.tymastrangelo.springbreak.models.Vote;
import edu.elon.tymastrangelo.springbreak.models.VoteSubmission;
import edu.elon.tymastrangelo.springbreak.services.LocationService;
import edu.elon.tymastrangelo.springbreak.services.PersonService;
import edu.elon.tymastrangelo.springbreak.services.VoteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

import static org.springframework.http.HttpStatus.BAD_REQUEST;
import static org.springframework.http.HttpStatus.NOT_FOUND;

@RestController
@RequestMapping("springbreak")
public class VoteController {

    @Autowired
    private VoteService voteService;

    @Autowired
    private PersonService personService;

    @Autowired
    private LocationService locationService;

    // 9) Create a Vote
    @PostMapping("vote")
    public Vote createVote(@RequestBody VoteSubmission submission) {

        // voter exists?
        Person voter = personService.getPersonById(submission.getVoterId());
        if (voter == null) throw new ResponseStatusException(BAD_REQUEST, "Voter does not exist");

        // already voted?
        if (voteService.hasVoted(voter.getId()))
            throw new ResponseStatusException(BAD_REQUEST, "Person has already voted");

        // locations exist?
        Location c1 = locationService.getLocationById(submission.getLocationChoice1());
        Location c2 = locationService.getLocationById(submission.getLocationChoice2());
        Location c3 = locationService.getLocationById(submission.getLocationChoice3());

        if (c1 == null || c2 == null || c3 == null)
            throw new ResponseStatusException(BAD_REQUEST, "One or more location choices do not exist");

        return voteService.createVote(submission, voter, c1, c2, c3);
    }

    // 10) Get All Votes
    @GetMapping("votes")
    public List<Vote> getAllVotes() {
        return voteService.getAllVotes();
    }

    // 11) Get Single Vote For Person
    @GetMapping("vote/person/{id}")
    public Vote getVoteForPerson(@PathVariable String id) {
        Vote v = voteService.getVoteForPerson(id);
        if (v == null) throw new ResponseStatusException(NOT_FOUND, "Vote not found for person");
        return v;
    }

    // 12) Get Votes For A Location
    @GetMapping("votes/location/{id}")
    public List<Vote> getVotesForLocation(@PathVariable String id) {
        return voteService.getVotesForLocation(id);
    }

    // 13) Update Vote (by person id)
    @PutMapping("vote/person/{id}")
    public Vote updateVote(@PathVariable String id, @RequestBody VoteSubmission submission) {

        // person exists?
        Person p = personService.getPersonById(id);
        if (p == null) throw new ResponseStatusException(NOT_FOUND, "Person not found");

        // locations exist?
        Location c1 = locationService.getLocationById(submission.getLocationChoice1());
        Location c2 = locationService.getLocationById(submission.getLocationChoice2());
        Location c3 = locationService.getLocationById(submission.getLocationChoice3());

        if (c1 == null || c2 == null || c3 == null)
            throw new ResponseStatusException(BAD_REQUEST, "One or more location choices do not exist");

        Vote updated = voteService.updateVoteForPerson(id, c1, c2, c3);
        if (updated == null) throw new ResponseStatusException(NOT_FOUND, "Vote not found for person");
        return updated;
    }
}