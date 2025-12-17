package com.library.proj.Service;

import com.library.proj.Entity.User;
import com.library.proj.Error.ExceptionFound;
import com.library.proj.Repositry.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public User registerUser(User user) throws ExceptionFound {
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new ExceptionFound("Email already registered");
        }
        if (user.getRole() == null || user.getRole().isEmpty()) {
            user.setRole("USER");
        }
        return userRepository.save(user);
    }

    @Override
    public User login(String email, String password) throws ExceptionFound {
        return userRepository.findByEmail(email)
                .filter(u -> u.getPassword().equals(password))
                .orElseThrow(() -> new ExceptionFound("Invalid email or password"));
    }

    @Override
    public List<User> findAllUsers() {
        return userRepository.findAll();
    }
}
