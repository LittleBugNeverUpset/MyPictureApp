package com.littlebug.mypicture;

import com.littlebug.mypicture.mapper.UserMapper;
import com.littlebug.mypicture.model.dto.user.UserRegisterDTO;
import com.littlebug.mypicture.service.UserService;
import com.littlebug.mypicture.service.impl.UserServiceImpl;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@SpringBootTest(classes = MyPictureApplication.class)  // 确保有这个注解
@Transactional   // 测试后回滚，不污染数据库
public class UserControllerTest {

    @Autowired
    private UserServiceImpl userServiceImpl;

    @Test
    public void userRegisterTest(){
        UserRegisterDTO userRegisterDTO = new UserRegisterDTO();

        userRegisterDTO.setUserPassword("Aa@123456");
        userRegisterDTO.setUserAccount("LittleBug");
        userRegisterDTO.setCheckPassword("Aa@123456");

        userServiceImpl.userRegister(userRegisterDTO);

    }
}
