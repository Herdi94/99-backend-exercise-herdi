package com.api.client;

import com.api.dto.CreateUserRequestDTO;
import com.api.dto.UserListResponseDTO;
import com.api.dto.UserResponseDTO;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestClient;

@Component
public class UserServiceClient {

    private final RestClient restClient;

    public UserServiceClient(
            RestClient.Builder builder,
            @Value("${user.service.base-url}") String baseUrl) {

        this.restClient = builder
                .baseUrl(baseUrl)
                .build();
    }

    public UserListResponseDTO getUsers(
            Integer pageNum,
            Integer pageSize) {

        return restClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/users")
                        .queryParam("page_num", pageNum)
                        .queryParam("page_size", pageSize)
                        .build())
                .retrieve()
                .body(UserListResponseDTO.class);
    }

    public UserResponseDTO getUserById(Long userId) {

        return restClient.get()
                .uri("/users/{id}", userId)
                .retrieve()
                .body(UserResponseDTO.class);
    }

    public UserResponseDTO createUser(CreateUserRequestDTO request) {

        MultiValueMap<String, String> formData =
                new LinkedMultiValueMap<>();

        formData.add("name", request.getName());

        return restClient.post()
                .uri("/users")
                .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                .body(formData)
                .retrieve()
                .body(UserResponseDTO.class);
    }
}
