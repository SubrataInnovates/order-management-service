package com.orderservice.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.orderservice.dto.response.ProductResponse;

@FeignClient(
		name="product-service",
		url="${service.product.base-url}"
		)
public interface ProductFeignClient 
{
	@GetMapping("/api/products/{id}")
	ProductResponse getProductById(@PathVariable("id")Long productId);
}
