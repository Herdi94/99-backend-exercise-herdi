package com.api.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ListingResponseDTO {
    private Long id;

    @JsonProperty("user_id")
    private Long userId;

    @JsonProperty("listing_type")
    private String listingType;

    private Long price;

    @JsonProperty("created_at")
    private Long createdAt;

    @JsonProperty("updated_at")
    private Long updatedAt;
}
