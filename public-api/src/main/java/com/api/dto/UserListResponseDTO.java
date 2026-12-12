package com.api.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class UserListResponseDTO {
    private Boolean result;
    private List<UserResponseDTO> users;

    private Integer page_num;
    private Integer page_size;
}
