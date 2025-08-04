package com.example.setup.service;

import com.example.setup.constant.ErrorCode;
import com.example.setup.entity.Account;
import com.example.setup.exception.GlobalException;
import com.example.setup.mapper.AccountMapper;
import com.example.setup.constant.Role;
import com.example.setup.model.request.LoginRequest;
import com.example.setup.model.request.RegisterRequest;
import com.example.setup.model.response.APIResponse;
import com.example.setup.model.response.AccountResponse;
import com.example.setup.repository.AccountRepository;
import com.example.setup.service.impl.IAuthentication;
import com.example.setup.util.EnumUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


@Service
public class AuthenticationService implements UserDetailsService, IAuthentication {

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AccountMapper accountMapper;
    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private AccountRepository accountRepository;
    @Autowired
    private EmailService emailService;
    @Autowired
    private TokenService tokenService;


    @Override
    public APIResponse<AccountResponse> register(final RegisterRequest registerRequest) {
        // Map RegisterRequest => Account
        Account account = accountMapper.toAccount(registerRequest);
        account.setRole(Role.CUSTOMER);

        try {
            // Mã hóa mật khẩu trước khi lưu
            account.setPassword(passwordEncoder.encode(account.getPassword()));

            // Lưu tài khoản vào DB
            Account newAccount = accountRepository.save(account);

            // Tạo response thành công
            APIResponse<AccountResponse> apiResponse = new APIResponse<>();
            apiResponse.setMessage("Register successful");
            apiResponse.setResult(accountMapper.toAccountResponse(newAccount));
            return apiResponse;

        } catch (Exception e) {
            // Kiểm tra lỗi từ database
            String errorMessage = e.getMessage().toLowerCase();
            System.out.println(errorMessage);
            if (errorMessage.contains("email")) {
                throw new GlobalException(ErrorCode.EMAIL_EXITED);
            } else if (errorMessage.contains("phone")) {
                throw new GlobalException(ErrorCode.PHONE_EXITED);
            } else {
                throw new GlobalException(ErrorCode.OTHER);
            }
        }
    }






    @Override
    public APIResponse<AccountResponse> login(LoginRequest loginRequest) {
        try {
            Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
                    loginRequest.getEmail(),
                    loginRequest.getPassword()
            ));
            Account account = (Account) authentication.getPrincipal();
            AccountResponse accountResponse = accountMapper.toAccountResponse(account);
            accountResponse.setToken(tokenService.generateToken(account));
            APIResponse<AccountResponse> apiResponse = new APIResponse<>();
            apiResponse.setMessage("Login successful");
            apiResponse.setResult(accountResponse);
            return apiResponse;
        } catch (Exception e) {
            throw new GlobalException(ErrorCode.INVALID_CREDENTIALS);
        }
    }


    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        return accountRepository.findAccountByEmail(email);
    }
}
