
package com.example.setup.api;

import com.example.setup.entity.Product;
import com.example.setup.model.request.ProductRequest;
import com.example.setup.model.response.APIResponse;
import com.example.setup.model.response.ProductResponse;
import com.example.setup.service.ProductService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/product")
@CrossOrigin("*")
@SecurityRequirement(name = "api")
public class ProductAPI {

       @Autowired
       private ProductService productService;

       @PostMapping
       public ResponseEntity<APIResponse<ProductResponse>> createProduct(@RequestBody ProductRequest productRequest) {
              return  ResponseEntity.ok(productService.createProduct(productRequest));
       }


}
