package com.nb.controller;

import com.nb.exception.UserException;
import com.nb.modal.User;
import com.nb.repository.UserRepository;
import com.nb.service.UserService;
import jakarta.validation.Valid;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/api/users")
    public ResponseEntity<User> createUser(@RequestBody @Valid  User user){
        User createdUser=userService.createUser(user);
        return new ResponseEntity<>(createdUser, HttpStatus.CREATED);
    }

    @GetMapping("/api/users/profile")
    public ResponseEntity<User> getUserProfile(@RequestHeader("Authorization")String jwt) throws Exception {
        User userFromJwt=userService.getUserFromJwt(jwt);
        return new ResponseEntity<>(userFromJwt, HttpStatus.OK);
    }

    @GetMapping("/api/users/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id) throws UserException{
        User user= userService.getUserById(id);
        return new ResponseEntity<>(user,HttpStatus.OK);
    }

    @PutMapping("/api/users/{id}")
    public ResponseEntity<String> updateUser(@RequestBody User user,
                           @PathVariable Long id) throws Exception {
        User updatedUser= userService.updateUser(id,user);
        return new ResponseEntity<>("User deleted",HttpStatus.OK);
    }

    @GetMapping("/api/users")
    public ResponseEntity<List<User>> getAllUser(){
        List<User> allUsers=userService.getAllUsers();
        return new ResponseEntity<>(allUsers,HttpStatus.OK);
    }

    @DeleteMapping("/api/users/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable Long id) throws UserException {
        userService.deleteUserById(id);
        return ResponseEntity.ok("User deleted successfully");
    }
}
