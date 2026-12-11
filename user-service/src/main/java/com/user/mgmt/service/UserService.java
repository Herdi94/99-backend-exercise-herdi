package com.user.mgmt.service;

import com.user.mgmt.model.User;
import org.springframework.data.domain.Page;

import java.util.Optional;

public interface UserService {
    public Page<User> getUsers(int pageNum, int pageSize) throws Exception;
    public Optional<User> getUserById(Integer id) throws Exception;
    public User createUser(String name) throws Exception;
}
