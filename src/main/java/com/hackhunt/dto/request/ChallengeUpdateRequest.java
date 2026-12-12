package com.hackhunt.dto.request;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;

@Getter
public class ChallengeUpdateRequest {



    @NotBlank(message = "Title cannot be blank")
    @Size(min=3,max=50,message = "Title must be between 3 and 50 characters")
    private String title;

    @NotBlank(message = "Difficulty cannot be blank")
    @Pattern(
            regexp = "^(Easy|Medium|Hard)$",
            message = "Difficulty must be one of the following: Easy, Medium, Hard"
    )
    private String difficulty;

}
