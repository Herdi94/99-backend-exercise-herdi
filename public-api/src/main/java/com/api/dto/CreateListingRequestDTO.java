package com.api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateListingRequestDTO {

    @NotNull
    @Positive
    private Long userId;

    @NotBlank
    @Pattern(regexp = "rent|sale", message = "listingType must be rent or sale")
    private String listingType;

    @NotNull
    @Positive
    private Long price;
}
