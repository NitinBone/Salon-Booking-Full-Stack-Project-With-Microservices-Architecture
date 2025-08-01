package com.nb.service.client;

import com.nb.payload.dto.CategoryDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(value = "CATEGORY-SERVICE", path = "/api/categories/salon-owner")
public interface CategoryFeignClient {

    @GetMapping("/salon/{salonId}/{categoryId}")
    ResponseEntity<CategoryDto> getCategoryBySalonAndId(
            @PathVariable Long salonId,
            @PathVariable("categoryId") Long categoryId);
}