package com.networkinventorytask.nisfrontend.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

    public record SiteResponse(
            Long id,
            String siteCode,
            String name,
            String address,
            String city,
            String countryCode,
            BigDecimal latitude,
            BigDecimal longitude,
            String status,
            LocalDateTime createdAt,
            LocalDateTime updatedAt
    ) {}


