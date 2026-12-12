package com.api.dto;

import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PublicListingCreateResponseDTO {
    private boolean result;
    private PublicListingResponseDTO listing;
}
