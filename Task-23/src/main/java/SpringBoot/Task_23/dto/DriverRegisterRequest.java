package SpringBoot.Task_23.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class DriverRegisterRequest {
    @NotBlank private String name;
    @Email private String email;
    private String password;
    @NotBlank private String phone;
    @NotBlank private String vehicleNumber;
    @NotBlank private String vehicleType;
}