package com.test.test_bbl.controller;

import com.test.test_bbl.dto.req.UserRequest;
import com.test.test_bbl.dto.res.UserResponse;
import com.test.test_bbl.service.UsersService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

  private final UsersService usersService;

  public UserController(UsersService usersService) {
    this.usersService = usersService;
  }

  @GetMapping()
  public ResponseEntity<List<UserResponse>> getAllUsers() {
    return ResponseEntity.ok(usersService.getAllUsers());
  }

  @GetMapping("/{userId}")
  public ResponseEntity<UserResponse> getUserById(@PathVariable Long userId) {
    return ResponseEntity.ok(usersService.getUserById(userId));
  }

  @PostMapping()
  public ResponseEntity<UserResponse> createUser(@Valid @RequestBody UserRequest userRequest) {
    UserResponse createdUser = usersService.createUser(userRequest);
    URI location =
        ServletUriComponentsBuilder.fromCurrentRequest()
            .path("/{userId}")
            .buildAndExpand(createdUser.getId())
            .toUri();
    return ResponseEntity.created(location).body(createdUser);
  }

  @PutMapping("/{userId}")
  public ResponseEntity<UserResponse> updateUser(
      @PathVariable Long userId, @Valid @RequestBody UserRequest userRequest) {
    return ResponseEntity.ok(usersService.updateUser(userId, userRequest));
  }

  @DeleteMapping("/{userId}")
  public ResponseEntity<Void> deleteUser(@PathVariable Long userId) {
    usersService.deleteUser(userId);
    return ResponseEntity.noContent().build();
  }
}
