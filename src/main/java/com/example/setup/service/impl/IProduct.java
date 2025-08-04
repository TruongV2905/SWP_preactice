
package com.example.setup.service.impl;


import com.example.setup.model.request.ProductRequest;
import com.example.setup.model.response.APIResponse;
import com.example.setup.model.response.ProductResponse;

public interface IProduct {
    APIResponse<ProductResponse> createProduct(ProductRequest productRequest);


}

