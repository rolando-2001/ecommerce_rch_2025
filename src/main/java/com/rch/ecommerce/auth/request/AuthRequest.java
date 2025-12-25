package com.rch.ecommerce.auth.request;


import com.rch.ecommerce.utilities.RegularExpUtility;
import com.rch.ecommerce.utilities.annotations.NotNullAndNotEmpty;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PROTECTED)
public class AuthRequest {
    @NotNullAndNotEmpty(message = "El correo electrónico es obligatorio")
    @Email(message =  "Debe ingresar un correo electrónico válido", regexp = RegularExpUtility.EMAIL_REGEX)
    private String email;

    @NotNullAndNotEmpty(message = "La contraseña es obligatoria")
    @Pattern(
            regexp = RegularExpUtility.PASSWORD_REGEX,
            message = "La contraseña debe tener al menos 8 caracteres, incluir una mayúscula, una minúscula, un número y un carácter especial"
    )
    private String password;
}
