package com.api.client;

import com.api.dto.CreateListingRequestDTO;
import com.api.dto.ListingListResponseDTO;
import com.api.dto.ListingServiceResponseDTO;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestClient;

@Component
public class ListingServiceClient {

    private final RestClient restClient;

    public ListingServiceClient(
            RestClient.Builder builder,
            @Value("${listing.service.base-url}") String baseUrl) {

        this.restClient = builder
                .baseUrl(baseUrl)
                .build();
    }

    public ListingServiceResponseDTO createListing(
            CreateListingRequestDTO request) {

        MultiValueMap<String, String> formData =
                new LinkedMultiValueMap<>();

        formData.add("user_id", request.getUserId().toString());
        formData.add("listing_type", request.getListingType());
        formData.add("price", request.getPrice().toString());

        return restClient.post()
                .uri("/listings")
                .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                .body(formData)
                .retrieve()
                .body(ListingServiceResponseDTO.class);
    }

    public ListingListResponseDTO getListings(
            Integer pageNum,
            Integer pageSize,
            Long userId) {

        return restClient.get()
                .uri(uriBuilder -> {
                    uriBuilder
                            .path("/listings")
                            .queryParam("page_num", pageNum)
                            .queryParam("page_size", pageSize);

                    if (userId != null) {
                        uriBuilder.queryParam("user_id", userId);
                    }

                    return uriBuilder.build();
                })
                .retrieve()
                .body(ListingListResponseDTO.class);
    }
}
