package com.example.setup.model.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Component;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
@Component
public class LoginRequest {
    @Email(message = "INVALID_EMAIL")
    @Column(unique = true)
    @Schema(example = "email valid")
    String email;
    @Size(min = 6, message = "PASSWORD_TOO_SHORT")
    @Schema(example = "Password must be longer than 6 digits")
    String password;
}
