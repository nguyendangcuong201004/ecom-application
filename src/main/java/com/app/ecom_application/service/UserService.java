package com.app.ecom_application.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.app.ecom_application.model.User;

@Service
public class UserService {

    private List<User> userList = new ArrayList<>();

    public List<User> fetchAllUsers() {
        return userList;
    }

    public void addUser(User user) {
        userList.add(user);
    }
}
