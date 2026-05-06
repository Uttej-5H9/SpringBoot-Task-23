package SpringBoot.Task_23.dto;

import lombok.Data;

@Data
public class DriverLoginRequest {

    private String email;
    private String password;
}
