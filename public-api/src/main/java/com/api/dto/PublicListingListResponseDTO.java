package com.api.dto;

import lombok.*;

import java.util.List;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PublicListingListResponseDTO {
    private boolean result;
    private List<PublicListingResponseDTO> listings;
}
