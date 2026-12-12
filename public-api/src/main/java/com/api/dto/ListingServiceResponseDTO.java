package com.api.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ListingServiceResponseDTO {
    private Boolean result;
    private ListingResponseDTO listing;
}
