package com.api.service.impl;

import com.api.client.ListingServiceClient;
import com.api.client.UserServiceClient;
import com.api.dto.*;
import com.api.service.PublicApiService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
@AllArgsConstructor
public class PublicApiServiceImpl implements PublicApiService {

    private final ListingServiceClient listingServiceClient;
    private final UserServiceClient userServiceClient;

    @Override
    public PublicListingListResponseDTO getListings(Integer pageNum, Integer pageSize, Long userId) throws Exception {
        ListingListResponseDTO response =
                listingServiceClient.getListings(
                        pageNum,
                        pageSize,
                        userId
                );

        if (response == null || response.getListings() == null) {
            return PublicListingListResponseDTO.builder()
                    .result(false)
                    .listings(Collections.emptyList())
                    .build();
        }

        List<PublicListingResponseDTO> listings =
                response.getListings()
                        .stream()
                        .map(this::listingWithUser)
                        .toList();

        return PublicListingListResponseDTO.builder()
                .result(response.getResult())
                .listings(listings)
                .build();
    }

    @Override
    public PublicListingCreateResponseDTO createListing(CreateListingRequestDTO requestDTO) throws Exception {
        UserResponseDTO user =
                userServiceClient.getUserById(requestDTO.getUserId());

        if (user == null) {
            throw new IllegalStateException("User not found");
        }

        ListingServiceResponseDTO response =
                listingServiceClient.createListing(requestDTO);

        if (response == null || response.getListing() == null) {
            throw new IllegalStateException(
                    "Failed to create listing"
            );
        }

        PublicListingResponseDTO listing =
                listingUser(response.getListing(), user);

        return PublicListingCreateResponseDTO.builder()
                .result(response.getResult())
                .listing(listing)
                .build();
    }

    private PublicListingResponseDTO listingWithUser(
            ListingResponseDTO listing) {

        UserResponseDTO user =
                userServiceClient.getUserById(listing.getUserId());

        return listingUser(listing, user);
    }

    private PublicListingResponseDTO listingUser(
            ListingResponseDTO listing,
            UserResponseDTO user) {

        return PublicListingResponseDTO.builder()
                .id(listing.getId())
                .userId(listing.getUserId())
                .listingType(listing.getListingType())
                .price(listing.getPrice())
                .createdAt(listing.getCreatedAt())
                .updatedAt(listing.getUpdatedAt())
                .user(user)
                .build();
    }
}
