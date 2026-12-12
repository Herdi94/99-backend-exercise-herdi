package com.user.mgmt.service.impl;

import com.user.mgmt.model.User;
import com.user.mgmt.repository.UserRepository;
import com.user.mgmt.service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.*;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@AllArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository repository;

    @Override
    public Page<User> getUsers(int pageNum, int pageSize) throws Exception {
        if (pageNum < 1 || pageSize < 1 || pageSize > 100) {
            throw new IllegalArgumentException("Invalid pagination parameters");
        }

        Pageable pageable = PageRequest.of(
                pageNum - 1,
                pageSize,
                Sort.by(Sort.Direction.DESC, "createDate")
        );

        return repository.findAll(pageable);
    }

    @Override
    public Optional<User> getUserById(Integer id) throws Exception {
        return repository.findById(id);
    }

    @Override
    @Transactional
    public User createUser(String name) throws Exception {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name is required");
        }

        User user = new User();
        user.setName(name.trim());

        return repository.save(user);
    }
}
