package com.example.todo.feature.register.repository;

import com.example.todo.feature.register.entity.UserInfo;
import org.springframework.data.repository.CrudRepository;

public interface UserInfoRepository extends CrudRepository<UserInfo,Long> {
}
