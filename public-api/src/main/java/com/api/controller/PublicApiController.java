package com.api.controller;

import com.api.client.ListingServiceClient;
import com.api.client.UserServiceClient;
import com.api.dto.*;
import com.api.service.PublicApiService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.HttpClientErrorException;

@RestController
@RequestMapping("/public-api")
@AllArgsConstructor
public class PublicApiController {

    private final UserServiceClient userServiceClient;
    private final ListingServiceClient listingServiceClient;
    private final PublicApiService publicApiService;

    @GetMapping("/users")
    public ResponseEntity<UserListResponseDTO> getUsers(@RequestParam(defaultValue = "1") Integer pageNum,
                                                       @RequestParam(defaultValue = "10") Integer pageSize) {
        UserListResponseDTO userListResponseDTO = userServiceClient.getUsers(pageNum, pageSize);
        return ResponseEntity.ok(userListResponseDTO);
    }

    @GetMapping("/users/{id}")
    public ResponseEntity<?> getUserById(@RequestParam Long userId) {
        try{
            UserResponseDTO userResponseDTO = userServiceClient.getUserById(userId);
            return ResponseEntity.ok(userResponseDTO);
        } catch (HttpClientErrorException.NotFound e) {
            return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(
                        java.util.Map.of(
                                "result", false,
                                "message", "User not found"
                        )
                );
    }
    }

    @PostMapping("/users")
    public ResponseEntity<UserResponseDTO> createUser(@RequestBody CreateUserRequestDTO request) {
        UserResponseDTO userResponseDTO = userServiceClient.createUser(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(userResponseDTO);
    }

    @GetMapping("listings")
    public ResponseEntity<PublicListingListResponseDTO> getListings(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) Long userId) throws Exception {

        PublicListingListResponseDTO responseDTO = publicApiService.getListings(
                pageNum,
                pageSize,
                userId
        );

        return ResponseEntity.ok(responseDTO);
    }

    @PostMapping("listings")
    public ResponseEntity<?> createListing(
            @RequestBody CreateListingRequestDTO request) throws Exception {

        try {
            PublicListingCreateResponseDTO response =
                    publicApiService.createListing(request);

            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(response);

        } catch (HttpClientErrorException.NotFound e) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(
                            java.util.Map.of(
                                    "result", false,
                                    "message", "User not found"
                            )
                    );
        }
    }
}
