package com.example.laba2;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/users")
public class UserController {

    private final UserRepository userRepository;

    public UserController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("form", new Users());
        model.addAttribute("users", userRepository.findAll());
        model.addAttribute("editMode", false);
        return "users";
    }

    @GetMapping("/{id}")
    public String edit(@PathVariable Long id, Model model) {
        Users user = userRepository.findById(id).orElse(new Users());
        model.addAttribute("form", user);
        model.addAttribute("users", userRepository.findAll());
        model.addAttribute("editMode", true);
        return "users";
    }

    @PostMapping
    public String create(Users users) {
        userRepository.save(users);
        return "redirect:/users";
    }

    @PutMapping("/update/{id}")
    public String updatePost(@PathVariable Long id, Users usersForm) {
        Users u = userRepository.findById(id).orElseThrow();
        u.setName(usersForm.getName());
        userRepository.save(u);
        return "redirect:/users";
    }

    @DeleteMapping("/delete/{id}")
    public String deletePost(@PathVariable Long id) {
        userRepository.deleteById(id);
        return "redirect:/users";
    }
}
