package com.example.OnetoOne;

import com.example.OnetoOne.Entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/save")
    public User SaveUser(@RequestBody User user)
    {
       return userRepository.save(user);

    }

    @GetMapping("/{id}")
    public User getUserById(@PathVariable Long id)
    {
        return userRepository.findById(id).orElse(null);
    }

    @GetMapping
    public List<User> getAllUers()
    {
        return userRepository.findAll();
    }





}
