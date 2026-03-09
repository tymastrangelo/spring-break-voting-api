package edu.elon.tymastrangelo.springbreak.models;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class VoteSubmission {
    private String voterId;
    private String locationChoice1;
    private String locationChoice2;
    private String locationChoice3;
}