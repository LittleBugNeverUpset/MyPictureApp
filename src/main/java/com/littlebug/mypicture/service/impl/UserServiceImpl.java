package com.littlebug.mypicture.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.littlebug.mypicture.model.dto.user.UserLoginDTO;
import com.littlebug.mypicture.model.dto.user.UserRegisterDTO;
import com.littlebug.mypicture.model.entity.User;
import com.littlebug.mypicture.service.UserService;
import com.littlebug.mypicture.mapper.UserMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import cn.hutool.core.util.StrUtil;
import com.littlebug.mypicture.exceptions.BusinessException;
import com.littlebug.mypicture.exceptions.ErrorCode;

import java.util.Date;

/**
* @author 种昊阳
* @description 针对表【user(用户)】的数据库操作Service实现
* @createDate 2025-11-07 20:37:41
*/
@Slf4j
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User>
    implements UserService{

    /**
     * 用户注册
     *
     */
    @Override
    public Long userRegister(UserRegisterDTO userRegisterDTO) {
        if (StrUtil.hasBlank(userRegisterDTO.getUserPassword(),userRegisterDTO.getCheckPassword(),userRegisterDTO.getUserAccount())) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "参数缺失");
        }
        if(!userRegisterDTO.checkUserAccount()){
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "账号应当由字母或数字组成，于4到20位之间");
        }
        if(!userRegisterDTO.isPasswordEqual()) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "两次驶入密码不一致");
        }
        if(!userRegisterDTO.checkUserPassword()) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "密码至少6位，包括至少1个大写字母，1个小写字母，1个数字，1个特殊字符");
        }
        // 检查用户账号是否已经存在
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("userAccount", userRegisterDTO.getUserAccount());
        User user = this.getOne(queryWrapper);
        if( user!=null){
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "用户已存在");
        }
        //TODO
        //用户密码未加密
        User newUser = new User();
        newUser.setCreatetime(new Date());
        newUser.setUseraccount(userRegisterDTO.getUserAccount());
        newUser.setUserpassword(userRegisterDTO.getUserPassword());
        newUser.setUsername("默认用户" +System.currentTimeMillis());
        newUser.setUserrole("user");
        boolean saveResult = this.save(newUser);
        if(!saveResult){
            throw new BusinessException(ErrorCode.SYSTEM_ERROR, "注册失败，数据库异常");
        }
        return newUser.getId();
    }

    @Override
    public String userLogin(UserLoginDTO userLoginDTO) {
        return "";
    }
}




