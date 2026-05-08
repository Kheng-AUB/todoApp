package com.example.todo.feature.register.service;

import com.example.todo.feature.register.entity.UserInfo;
import com.example.todo.feature.register.repository.UserInfoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserInfoService {

    @Autowired
    UserInfoRepository userInfoRepository;

    public void register(UserInfo userInfo) {
        userInfoRepository.save(userInfo);
    }
}
