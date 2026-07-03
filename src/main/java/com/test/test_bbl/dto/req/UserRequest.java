package com.test.test_bbl.dto.req;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class UserRequest {
  @NotBlank(message = "name must not be empty")
  private String name;

  @NotBlank(message = "username must not be empty")
  private String username;

  @NotBlank(message = "email must not be empty")
  @Email(message = "email must be a valid email address")
  private String email;

  private String phone;
  private String website;

}
