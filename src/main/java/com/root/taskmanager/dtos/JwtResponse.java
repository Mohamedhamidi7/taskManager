package com.root.taskmanager.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.RequiredArgsConstructor;

@Builder
public record JwtResponse(
        String token
) {
}
