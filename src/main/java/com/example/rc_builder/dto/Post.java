package com.example.rc_builder.dto;

public record Post(
        Long userId,
        Long id,
        String title,
        String body
) {}
