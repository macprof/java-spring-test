package com.test.test_bbl.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserModel {
  private long id;
  private String name;
  private String username;
  private String email;
  private String phone;
  private String website;
}
