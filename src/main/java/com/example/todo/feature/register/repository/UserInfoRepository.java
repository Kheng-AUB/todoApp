package com.example.todo.feature.register.repository;

import com.example.todo.feature.register.entity.UserInfo;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;


public interface UserInfoRepository extends CrudRepository<UserInfo, Long> {

    @Query(value = "SELECT * FROM TBL_USER_INFO WHERE USER_NAME = :username",
            nativeQuery = true)
    UserInfo findByUserName(String username);

}
