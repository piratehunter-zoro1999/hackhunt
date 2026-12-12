package com.hackhunt.service;

import com.hackhunt.dto.response.ChallengeResponse;
import com.hackhunt.dto.request.ChallengeUpdateRequest;
import com.hackhunt.entity.Challenge;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

@Service
public class ChallengeService {

    private List<Challenge> challenges = new ArrayList<>();

    public ChallengeService() {
        challenges.add(new Challenge(1L, "Challenge 1", "Easy"));
        challenges.add(new Challenge(2L, "Challenge 2", "Medium"));
        challenges.add(new Challenge(3L, "Challenge 3", "Hard"));
    }



    public List<Challenge> getChallenges(){
       return challenges;
    }

    public Challenge addChallenge(Challenge challenge){

        for(Challenge c : challenges){
            if(c.getId().equals(challenge.getId())){
                throw new IllegalArgumentException(
                        "Chanlenge with id "+challenge.getId()+" already exist"
                );
            }
        }

        challenges.add(challenge);

        return challenge;
    }
    public ChallengeResponse getChallengeById(Long id){


        ChallengeResponse challengeResponse = null;

        for(Challenge excitingChallenge : challenges){
            if(excitingChallenge.getId().equals(id)){
                challengeResponse = new ChallengeResponse(
                        excitingChallenge.getId(),
                        excitingChallenge.getTitle(),
                        excitingChallenge.getDifficulty()
                );
                break;
            }
        }

        if(challengeResponse == null){
            throw new NoSuchElementException(
                    "Challenge with id " + id + " notfound!");
        }
        return challengeResponse;
    }

    public ChallengeResponse updateChallengeById(Long id, ChallengeUpdateRequest request){


        for(Challenge c : challenges){

            if(c.getId().equals(id)) {
                c.setTitle(request.getTitle());
                c.setDifficulty(request.getDifficulty());

                return new ChallengeResponse(
                        c.getId(), c.getTitle(), c.getDifficulty()
                );
            }
        }

        throw new NoSuchElementException("Challenge with id "+ id + " notfound ");


    }

    public void deleteChallengeById(Long id){

       if(!challenges.removeIf(c -> c.getId().equals(id))){
           throw new NoSuchElementException(
                   "Challenge with id " + id + " notfound!"
           );
       }

    }
}
