package com.ecohome.product_service.user.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UserStatsDTO {

    private String username;

    private Long productCount;
}
