
package com.example.setup.mapper;

import com.example.setup.entity.Product;
import com.example.setup.model.request.ProductRequest;
import com.example.setup.model.response.ProductResponse;
import org.mapstruct.Mapper;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;


@Mapper(componentModel = "spring")
public interface ProductMapper {
    Product toProduct(ProductRequest request);
    ProductResponse toProductResponse(Product account);
}

