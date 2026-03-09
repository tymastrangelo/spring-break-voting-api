package edu.elon.tymastrangelo.springbreak.services;

import edu.elon.tymastrangelo.springbreak.models.Location;
import edu.elon.tymastrangelo.springbreak.models.Person;
import edu.elon.tymastrangelo.springbreak.models.Vote;
import edu.elon.tymastrangelo.springbreak.models.VoteSubmission;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class VoteService {

    private final List<Vote> voteList = new ArrayList<>();

    // helps enforce "one vote per person"
    private final Map<String, Vote> voteByVoterId = new HashMap<>();

    public Vote createVote(VoteSubmission submission, Person voter, Location c1, Location c2, Location c3) {
        Vote vote = new Vote();
        vote.setId(UUID.randomUUID().toString());
        vote.setVoter(voter);
        vote.setChoice1(c1);
        vote.setChoice2(c2);
        vote.setChoice3(c3);

        voteList.add(vote);
        voteByVoterId.put(voter.getId(), vote);
        return vote;
    }

    public boolean hasVoted(String voterId) {
        return voteByVoterId.containsKey(voterId);
    }

    public List<Vote> getAllVotes() {
        return voteList;
    }

    public Vote getVoteForPerson(String personId) {
        return voteByVoterId.get(personId);
    }

    public List<Vote> getVotesForLocation(String locationId) {
        return voteList.stream()
                .filter(v ->
                        (v.getChoice1() != null && locationId.equals(v.getChoice1().getId())) ||
                                (v.getChoice2() != null && locationId.equals(v.getChoice2().getId())) ||
                                (v.getChoice3() != null && locationId.equals(v.getChoice3().getId()))
                )
                .collect(Collectors.toList());
    }

    public Vote updateVoteForPerson(String personId, Location c1, Location c2, Location c3) {
        Vote existing = voteByVoterId.get(personId);
        if (existing == null) return null;

        existing.setChoice1(c1);
        existing.setChoice2(c2);
        existing.setChoice3(c3);
        return existing;
    }
}