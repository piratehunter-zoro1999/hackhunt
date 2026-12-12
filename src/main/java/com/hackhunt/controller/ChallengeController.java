package com.hackhunt.controller;

import com.hackhunt.dto.response.ChallengeResponse;
import com.hackhunt.dto.request.ChallengeUpdateRequest;
import com.hackhunt.entity.Challenge;
import com.hackhunt.reponse.ApiResponse;
import com.hackhunt.service.ChallengeService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/challenges")

@AllArgsConstructor

public class ChallengeController {

    private final ChallengeService challengeService;

    @GetMapping()
    public List<Challenge> getChallenges(){
        return  challengeService.getChallenges();
    }

    @PostMapping("/add")
    public ResponseEntity<ApiResponse<ChallengeResponse>> addChallenge(
            @RequestBody Challenge challenge){

        Challenge newChallenge = challengeService.addChallenge(challenge);

        ChallengeResponse challengeResponse = new ChallengeResponse(
                newChallenge.getId(),
                newChallenge.getTitle(),
                newChallenge.getDifficulty()
        );


        ApiResponse<ChallengeResponse> response= new ApiResponse<>(
                true,
                "Challenge added successfully",
                 challengeResponse

        );


        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ChallengeResponse>> getChallengeById(
            @PathVariable Long id ) throws Exception {

        ChallengeResponse challengeResponse = challengeService.getChallengeById(id);


        ApiResponse<ChallengeResponse> response = new ApiResponse<>(
                true,
                "Challenge with id "+ id + "fetched successfully",
                challengeResponse
        );

        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<ChallengeResponse>> updateChallengeById(
            @PathVariable Long id, @Valid @RequestBody ChallengeUpdateRequest request
            ){
        ChallengeResponse updatedChallengeById =
                challengeService.updateChallengeById(id,request);

        ApiResponse<ChallengeResponse> response = new ApiResponse<>(
                true,
                "Challenge with id "+id+ " updated successfully",
                updatedChallengeById
        );

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> deleteChallengeById(@PathVariable Long id){

        challengeService.deleteChallengeById(id);

        return ResponseEntity.status(204).build();
    }
}