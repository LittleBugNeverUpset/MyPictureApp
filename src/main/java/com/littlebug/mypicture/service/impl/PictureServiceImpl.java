package com.littlebug.mypicture.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.littlebug.mypicture.model.entity.Picture;
import com.littlebug.mypicture.service.PictureService;
import com.littlebug.mypicture.mapper.PictureMapper;
import org.springframework.stereotype.Service;

/**
* @author 种昊阳
* @description 针对表【picture(图片)】的数据库操作Service实现
* @createDate 2025-11-07 20:37:41
*/
@Service
public class PictureServiceImpl extends ServiceImpl<PictureMapper, Picture>
    implements PictureService{

}




