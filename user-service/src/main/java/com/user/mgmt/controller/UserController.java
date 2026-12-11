package com.user.mgmt.controller;

import com.user.mgmt.model.User;
import com.user.mgmt.service.UserService;
import com.user.mgmt.service.impl.UserServiceImpl;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.LinkedHashMap;
import java.util.Map;

@RestController
@RequestMapping("/users")
@AllArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping
    public Map<String, Object> getUsers(
            @RequestParam(defaultValue = "1") int page_num,
            @RequestParam(defaultValue = "10") int page_size
    ) throws Exception {
        Page<User> page = userService.getUsers(page_num, page_size);

        Map<String, Object> response = new LinkedHashMap<>();
        response.put("result", true);
        response.put("users", page.getContent());
        response.put("page_num", page_num);
        response.put("page_size", page_size);

        return response;
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getUser(@PathVariable Integer id) throws Exception {
        return userService.getUserById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping(consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    public ResponseEntity<?> createUser(
            @RequestParam String name
    ) {
        try {
            User user = userService.createUser(name);
            return ResponseEntity.status(HttpStatus.CREATED).body(user);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(
                    Map.of("result", false, "message", e.getMessage())
            );
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
