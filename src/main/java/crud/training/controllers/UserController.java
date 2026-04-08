package crud.training.controllers;

import crud.training.models.User;
import crud.training.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
@CrossOrigin(origins = "*")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("/get-all")
    public List<User> getAll(){
        return userService.getAll();
    }

    @GetMapping("/get-user/{id}")
    public User getUser(@PathVariable Long id) {
        return userService.getUser(id);
    }

    @PostMapping("/create")
    public User createUser (@RequestBody User user) {
        return userService.createUser(user);
    }

    @PatchMapping("/{id}/name-update")
    public User updtName(@PathVariable Long id, @RequestBody User user) {
        return userService.updtName(id, user);
    }

    @PatchMapping("/{id}/age-update")
    public User updtAge(@PathVariable Long id, @RequestBody User user) {
        return userService.updtAge(id, user);
    }

    @PutMapping("/{id}/user-update")
    public User update(@PathVariable Long id, @RequestBody User user) {
        return userService.update(id, user);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteUser (@PathVariable Long id) {
        userService.deleteUser(id);
    }
}
