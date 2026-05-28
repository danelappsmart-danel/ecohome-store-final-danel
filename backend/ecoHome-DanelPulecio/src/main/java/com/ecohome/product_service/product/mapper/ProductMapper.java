package com.ecohome.product_service.product.mapper;

import com.ecohome.product_service.product.ProductEntity;
import com.ecohome.product_service.product.dto.ProductDTO;

public class ProductMapper {

    public static ProductDTO toDto(ProductEntity entity){
        return ProductDTO.builder()
                .id(entity.getId())
                .name(entity.getName())
                .price(entity.getPrice())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .userName(entity.getCreatedBy().getUsername())
                .build();
    }
}
