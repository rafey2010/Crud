package com.rafey.app.rest;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static jdk.dynalink.linker.support.Guards.isNull;

@RestController
//@RequiredArgsConstructor
@RequestMapping("/api/")
public class ApiControllers {

@Autowired
    private  UserRepo userRepo;

    @GetMapping ("")
    public String getPage()
    {
      return "Welcome";
    }

    @GetMapping("users")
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
    public ResponseEntity<res> deleteUser(@PathVariable Long id)
    {
        if (id==null)
        return new ResponseEntity<>(new res("Missing Fields",1), HttpStatus.BAD_REQUEST);
        User deleteUser = userRepo.findById(id).get();
        userRepo.delete(deleteUser);
        return new ResponseEntity<>(new res("Deleted",0), HttpStatus.BAD_REQUEST);
    }
}
