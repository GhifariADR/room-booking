package com.explore.securityApp.dto.room;

import lombok.*;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class CreateRoomRequest {

    @NotNull
    private Long id;

    @NotNull
    private String name;

    @NotNull
    private Integer capacity;
}
