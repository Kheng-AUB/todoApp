package com.example.todo.feature.register.service;

import com.example.todo.feature.register.entity.UserInfo;
import com.example.todo.feature.register.repository.UserInfoRepository;
import com.example.todo.feature.register.util.UserInfoUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

import static com.example.todo.feature.register.util.UserInfoUtil.encodePassword;
import static com.example.todo.feature.register.util.UserInfoUtil.verifyPassword;

@Service
public class UserInfoService {

    @Autowired
    UserInfoRepository userInfoRepository;

    public void register(UserInfo userInfo) {
        String encodePws = encodePassword(userInfo.getPassword());
        userInfo.setPassword(encodePws);
        userInfo.setInputDate(LocalDateTime.now());
        userInfo.setUpdateDate(LocalDateTime.now());
        userInfoRepository.save(userInfo);
    }

    // ====================== LOGIN - Verify Password ======================
    public boolean checkPassword(String rawPassword, String storedPassword) {
        return verifyPassword(rawPassword, storedPassword);
    }

    // ====================== Find User ======================
    public UserInfo findByUsername(String username) {
        return userInfoRepository.findByUserName(username);
    }

    public List<UserInfo> getAllUsers() {
        // filter out ADMIN user
        List<UserInfo> userList = (List<UserInfo>) userInfoRepository.findAll();
        return userList.stream()
                .filter(user -> !user.getUserName().equals("ADMIN"))
                .toList();
    }

    public UserInfo findById(Long id) {
        return userInfoRepository.findById(id).orElse(null);
    }

    public void updateUser(UserInfo userInfo) {
        userInfoRepository.save(userInfo);
    }

    public void deleteById(Long id) {
        userInfoRepository.deleteById(id);
    }

    public void toggleUserStatus(Long id) {
        UserInfo user = findById(id);
        if (user != null) {
            user.setActive(!user.isActive());
            user.setUpdateDate(LocalDateTime.now());
            userInfoRepository.save(user);
        }
    }

}
