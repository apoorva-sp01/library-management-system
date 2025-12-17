package com.library.proj.Service;

import com.library.proj.Entity.User;
import com.library.proj.Error.ExceptionFound;

import java.util.List;

public interface UserService {

    User registerUser(User user) throws ExceptionFound;

    User login(String email, String password) throws ExceptionFound;

    List<User> findAllUsers();
}
