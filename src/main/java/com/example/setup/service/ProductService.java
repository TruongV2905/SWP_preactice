
package com.example.setup.service;

import com.example.setup.model.request.ProductRequest;
import com.example.setup.model.response.APIResponse;
import com.example.setup.model.response.ProductResponse;
import com.example.setup.repository.ProductRepository;
import com.example.setup.service.impl.IProduct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProductService implements IProduct {
      @Autowired
      private ProductRepository productRepository;


      @Override
      public APIResponse<ProductResponse> createProduct(ProductRequest productRequest) {
            return null;
      }
}
