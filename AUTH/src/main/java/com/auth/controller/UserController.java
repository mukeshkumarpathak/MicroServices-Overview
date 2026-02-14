package com.auth.controller;

import com.auth.exception.BadRequestException;
import com.auth.model.JwtTokenResponse;
import com.auth.model.LoginRequest;
import com.auth.model.User;
import com.auth.model.UserDto;
import com.auth.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class UserController {
   private final UserService userService;

   public UserController(UserService userService) {
      this.userService = userService;
   }

   @PostMapping("/register-user")
   public ResponseEntity<UserDto> registerUser(@RequestBody User user){
      UserDto savedUser = userService.saveUser(user);
      return new ResponseEntity<>(savedUser, HttpStatus.CREATED);
   }

   @PostMapping("/generate-token")
   public JwtTokenResponse generateToken(@RequestBody LoginRequest loginRequest){
      return userService.authenticateAndGenerateToken(loginRequest.getUsername(), loginRequest.getPassword());
   }
}
