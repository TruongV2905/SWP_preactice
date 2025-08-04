package com.example.setup.model.request;

import com.example.setup.constant.Role;
import com.example.setup.util.EnumUtil;
import com.example.setup.validator.enumValidator.EnumValidator;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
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
public class RegisterRequest {


    @NotBlank(message = "FULL_NAME_REQUIRED")
    @Schema(example = "full name not blank")
    String fullname;

    @Email(message = "INVALID_EMAIL")
    @Schema(example = "email valid")
    @Column(unique = true)
    String email;

    @Pattern(regexp = "(84|0[3|5|7|8|9])+(\\d{8})", message = "INVALID_PHONE_NUMBER")
    @Column(unique = true)
    @Schema(example = "phone number valid")
    String phone;

    @Size(min = 6, message = "PASSWORD_TOO_SHORT")
    @Schema(example = "Password must be longer than 6 digits")
    String password;

    @EnumValidator(enumClass = Role.class)
    @Schema(example = "CUSTOMER | ADMIN | STAFF")
    Role role;

}
