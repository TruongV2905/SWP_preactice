package com.example.setup.service.impl;

import com.example.setup.model.request.LoginRequest;
import com.example.setup.model.request.RegisterRequest;
import com.example.setup.model.response.APIResponse;
import com.example.setup.model.response.AccountResponse;

public interface IAuthentication {

    APIResponse<AccountResponse> register(RegisterRequest registerRequest);


    APIResponse<AccountResponse> login(LoginRequest loginRequest);
}
