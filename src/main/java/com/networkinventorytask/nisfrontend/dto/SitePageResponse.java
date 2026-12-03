package com.networkinventorytask.nisfrontend.dto;

import java.util.List;

public record SitePageResponse(
        List<SiteResponse> content,
        int number,
        int size,
        long totalElements,
        int totalPages
) {}