package com.api.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class ListingListResponseDTO {
    private Boolean result;
    private List<ListingResponseDTO> listings;
}
