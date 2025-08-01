package com.nb.service;

import com.nb.exception.UserException;
import com.nb.modal.User;
import org.springframework.stereotype.Service;

import java.util.List;

public interface UserService {
    User createUser(User user);
    User updateUser(Long id,User user) throws Exception;
    User getUserById(Long id) throws UserException;
    List<User> getAllUsers();
    void deleteUserById(Long id) throws UserException;
    User getUserFromJwt(String jwt) throws Exception;
}
