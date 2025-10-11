package com.rafey.app.rest;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/")
public class ApiControllers {


    private final UserRepo userRepo;

    @GetMapping ("")
    public Res getPage()
    {
      return new Res("Welcome",0) ;
    }

    @GetMapping("users")
    public List<User> getUsers()
    {
        return userRepo.getAllUsers();
    }

    @GetMapping("select")
    public List<User> getSpecificUsers()
    {
        return userRepo.getSpecificUsers(20);
    }
    @PostMapping("save")
    public ResponseEntity<Res> saveUser(@RequestBody User user)
    {
        if (user.getFirstName()==null || user.getFirstName().isBlank())
           return new ResponseEntity<>(new Res("Missing Fields",1), HttpStatus.BAD_REQUEST);
        userRepo.save(user);
        return new ResponseEntity<>(new Res("Success",0), HttpStatus.CREATED);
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
    public ResponseEntity<Res> deleteUser(@PathVariable Long id)
    {

        User deleteUser = userRepo.findById(id).get();
        userRepo.delete(deleteUser);
        return new ResponseEntity<>(new Res("Deleted",0), HttpStatus.BAD_REQUEST);
    }
}
