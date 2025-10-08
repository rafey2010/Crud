package com.rafey.app.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController

public class ApiControllers {

    @Autowired
    private UserRepo userRepo;

    @GetMapping ("/")
    public String getPage()
    {
      return "Welcome";
    }

    @GetMapping("/users")
    public List<User> getUsers()
    {
        return userRepo.findAll();
    }
    @PostMapping("save")
    public String saveUser(@RequestBody User user)
    {
        userRepo.save(user);
        return "saved...";
    }
    @PutMapping("update/{id}")
    public String updateUser(@PathVariable Long id,@RequestBody User user)
    {
        User updatedUser = userRepo.findById(id).get();
        updatedUser.setFirstName(user.getFirstName());
        updatedUser.setLastName(user.getLastName());
        updatedUser.setOccupation(user.getOccupation());
        updatedUser.setAge(user.getAge());
        userRepo.save(updatedUser);
        return "updated...";
    }
    @DeleteMapping("delete/{id}")
    public String deleteUser(@PathVariable Long id)
    {
        User deleteUser = userRepo.findById(id).get();
        userRepo.delete(deleteUser);
        return "Delete user with the id: "+id;

    }
}
