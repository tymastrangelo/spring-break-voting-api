package edu.elon.tymastrangelo.springbreak.models;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Vote {
    private String id;
    private Person voter;
    private Location choice1;
    private Location choice2;
    private Location choice3;
}