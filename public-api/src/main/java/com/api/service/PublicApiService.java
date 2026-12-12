package com.api.service;

import com.api.dto.CreateListingRequestDTO;
import com.api.dto.PublicListingCreateResponseDTO;
import com.api.dto.PublicListingListResponseDTO;

public interface PublicApiService {
    public PublicListingListResponseDTO getListings( Integer pageNum,
                                                     Integer pageSize,
                                                     Long userId) throws Exception;

    public PublicListingCreateResponseDTO createListing(CreateListingRequestDTO requestDTO) throws Exception;

}
