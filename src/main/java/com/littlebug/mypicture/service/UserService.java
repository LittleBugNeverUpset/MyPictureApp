package com.littlebug.mypicture.service;

import com.littlebug.mypicture.model.dto.user.UserLoginDTO;
import com.littlebug.mypicture.model.dto.user.UserRegisterDTO;
import com.littlebug.mypicture.model.entity.User;
import com.baomidou.mybatisplus.extension.service.IService;

/**
* @author 种昊阳
* @description 针对表【user(用户)】的数据库操作Service
* @createDate 2025-11-07 20:37:41
*/
public interface UserService extends IService<User> {

    /**
     * 用户注册
     * @param userRegisterDTO   用户注册DTO实体
     * @return                  新用户id
     */
    Long userRegister(UserRegisterDTO userRegisterDTO);

    /**
     *
     * @param userLoginDTO  用户登陆实体
     * @return
     */
    String userLogin(UserLoginDTO userLoginDTO);

}
