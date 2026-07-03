package com.test.test_bbl.service;

import com.test.test_bbl.dto.req.UserRequest;
import com.test.test_bbl.dto.res.UserResponse;
import com.test.test_bbl.exception.UserNotFoundException;
import com.test.test_bbl.model.UserModel;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class UsersService {
  private final Map<Long, UserModel> store = new ConcurrentHashMap<>();
  private final AtomicLong idSequence = new AtomicLong(0);

  @PostConstruct
  void seed() {
    List<UserModel> sampleUsers =
        List.of(
            new UserModel(
                idSequence.incrementAndGet(),
                "Leanne Graham",
                "Bret",
                "Sincere@april.biz",
                "1-770-736-8031 x56442",
                "hildegard.org"),
            new UserModel(
                idSequence.incrementAndGet(),
                "Ervin Howell",
                "Antonette",
                "Shanna@melissa.tv",
                "010-692-6593 x09125",
                "anastasia.net"),
            new UserModel(
                idSequence.incrementAndGet(),
                "Clementine Bauch",
                "Samantha",
                "Nathan@yesenia.net",
                "1-463-123-4447",
                "ramiro.info"));
    sampleUsers.forEach(user -> store.put(user.getId(), user));
  }

  public List<UserResponse> getAllUsers() {
    return store.values().stream()
        .map(
            user -> {
              UserResponse response = new UserResponse();
              response.setId(user.getId());
              response.setName(user.getName());
              response.setUsername(user.getUsername());
              response.setEmail(user.getEmail());
              response.setPhone(user.getPhone());
              response.setWebsite(user.getWebsite());
              return response;
            })
        .toList();
  }

  public UserResponse getUserById(Long id) {
    UserModel user = findUserOrThrow(id);
    UserResponse response = new UserResponse();
    response.setId(user.getId());
    response.setName(user.getName());
    response.setUsername(user.getUsername());
    response.setEmail(user.getEmail());
    response.setPhone(user.getPhone());
    response.setWebsite(user.getWebsite());
    return response;
  }

  public UserResponse createUser(UserRequest request) {
    long id = idSequence.incrementAndGet();
    UserModel user = new UserModel();
    user.setId(id);
    mapRequest(user, request);
    store.put(id, user);
    UserResponse response = new UserResponse();
    response.setId(user.getId());
    response.setName(user.getName());
    response.setUsername(user.getUsername());
    response.setEmail(user.getEmail());
    response.setPhone(user.getPhone());
    response.setWebsite(user.getWebsite());
    return response;
  }

  public UserResponse updateUser(Long id, UserRequest request) {
    UserModel user = findUserOrThrow(id);
    mapRequest(user, request);
    store.put(id, user);
    UserResponse response = new UserResponse();
    response.setId(user.getId());
    response.setName(user.getName());
    response.setUsername(user.getUsername());
    response.setEmail(user.getEmail());
    response.setPhone(user.getPhone());
    response.setWebsite(user.getWebsite());
    return response;
  }

  public void deleteUser(Long id) {
    UserModel model = store.remove(id);
    if (model == null) {
      throw new UserNotFoundException(id);
    }
  }

  private UserModel findUserOrThrow(Long id) {
    UserModel user = store.get(id);
    if (user == null) {
      throw new UserNotFoundException(id);
    }
    return user;
  }

  private void mapRequest(UserModel user, UserRequest request) {
    user.setName(request.getName());
    user.setUsername(request.getUsername());
    user.setEmail(request.getEmail());
    user.setPhone(request.getPhone());
    user.setWebsite(request.getWebsite());
  }
}
