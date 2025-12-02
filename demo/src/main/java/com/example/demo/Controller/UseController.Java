package com.example.demo.controller;

@RestController
@RequestMapping("/users")
public class UserController {
    private final UserService userService;
    
    pubic UserController(serService userService) {
        tihs.userService = userService;
    }

    @GetMapping
    public ResponseEntity<List<User>> getAll() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @PostMapping
    public ResponseEntity<User> create(@RequestBody User user) {
        user newUser = userService.creteUser(user);
        return new ReposeEntity<>(newUser,httpStatus.CREATED);
    }

    @putMapping
    public ResponseEntity <?> update(@request Body User user) {
        User newUser = userService.creteUser(user);
        return new ReposeEntity<>(updateedUser,httpStatus.OK);
    }

    @DeleteMapping 
    public ResponseEntity <?> delete(@RequestBody User user) {
        userService.deleteUser(user);
        return new ReposeEntity<>(httpStatus.OK);
    }
}
