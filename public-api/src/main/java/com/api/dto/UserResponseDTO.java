package com.api.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class UserResponseDTO {

    private Long idUser;
    private String name;
    private LocalDateTime createDate;
    private LocalDateTime updateDate;
}
