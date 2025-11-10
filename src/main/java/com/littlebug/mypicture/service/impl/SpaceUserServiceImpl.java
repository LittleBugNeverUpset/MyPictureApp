package com.littlebug.mypicture.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.littlebug.mypicture.model.entity.SpaceUser;
import com.littlebug.mypicture.service.SpaceUserService;
import com.littlebug.mypicture.mapper.SpaceUserMapper;
import org.springframework.stereotype.Service;

/**
* @author 种昊阳
* @description 针对表【space_user(空间用户关联)】的数据库操作Service实现
* @createDate 2025-11-07 20:37:41
*/
@Service
public class SpaceUserServiceImpl extends ServiceImpl<SpaceUserMapper, SpaceUser>
    implements SpaceUserService{

}




