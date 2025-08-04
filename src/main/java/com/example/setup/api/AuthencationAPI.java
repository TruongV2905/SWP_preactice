package com.example.setup.api;

import com.example.setup.model.request.LoginRequest;
import com.example.setup.model.request.RegisterRequest;
import com.example.setup.model.response.APIResponse;
import com.example.setup.model.response.AccountResponse;
import com.example.setup.service.AuthenticationService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/auth")
@CrossOrigin("*")
@SecurityRequirement(name = "api")
public class AuthencationAPI {

//    @Autowired
//    private SimpMessagingTemplate messagingTemplate;

    @Autowired
    private AuthenticationService authenticationService;

    @PostMapping("register")
    public ResponseEntity<APIResponse<AccountResponse>> register(
            @Valid @RequestBody RegisterRequest registerRequest) {
        APIResponse<AccountResponse> response = authenticationService.register(registerRequest);
        return ResponseEntity.ok(response);
    }

    @PostMapping("login")
    public ResponseEntity<APIResponse<AccountResponse>> login(@Valid @RequestBody LoginRequest loginRequest) {

//        messagingTemplate.convertAndSend("./topic/root", "Create ");
        return ResponseEntity.ok(authenticationService.login(loginRequest));
    }
}
