package com.test.test_bbl.dto.res;

import lombok.Data;

@Data
public class UserResponse {
  private Long id;
  private String name;
  private String username;
  private String email;
  private String phone;
  private String website;
}
