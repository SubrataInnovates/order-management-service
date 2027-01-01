//package com.orderservice.client;
//
//
//import lombok.RequiredArgsConstructor;
//import org.springframework.stereotype.Component;
//import org.springframework.web.client.RestClient;
//
//import com.orderservice.dto.response.ProductResponse;
//
//
//@Component
//@RequiredArgsConstructor
//public class ProductRestClient {
//  private final RestClient productRestClient;
//
//
//  public ProductResponse getProductById(Long productId){
//      return productRestClient
//              .get()
//              .uri("/api/products/{id}", productId)
//              .retrieve()
//              .body(ProductResponse.class);
//  }
//}