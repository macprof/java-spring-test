package com.test.test_bbl.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;

import com.test.test_bbl.dto.req.UserRequest;
import com.test.test_bbl.dto.res.UserResponse;
import com.test.test_bbl.exception.UserNotFoundException;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class UsersServiceTest {

  private UsersService usersService;

  @BeforeEach
  void setUp() {
    usersService = new UsersService();
    usersService.seed();
  }
  
  @Test
  void getAllUserSeedTest() {
    List<UserResponse> users = usersService.getAllUsers();

    assertThat(users).hasSize(3);
    assertThat(users)
        .extracting(UserResponse::getId)
        .containsExactlyInAnyOrder(1L, 2L, 3L);
  }

  @Test
  void getUserByIdTest() {
    UserResponse user = usersService.getUserById(1L);

    assertThat(user.getId()).isEqualTo(1L);
    assertThat(user.getName()).isEqualTo("Leanne Graham");
    assertThat(user.getUsername()).isEqualTo("Bret");
    assertThat(user.getEmail()).isEqualTo("Sincere@april.biz");
  }

}
