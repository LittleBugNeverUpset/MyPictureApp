package com.littlebug.mypicture.model.dto.user;

import java.io.Serial;
import java.io.Serializable;
/**
 * UserAdd面向系统管理员创建用户（如管理员在后台为其他用户批量 / 单独创建账号），属于系统管理功能。仅拥有管理员权限（@AuthCheck(mustRole = UserConstant.ADMIN_ROLE) 限制）的用户，用于管理系统用户列表。
 */
public class UserAddDTO implements Serializable {
    /**
     * 用户昵称
     */
    private String userName;
    /**
     * 用户账号
     */
    private String userAccount;
    /**
     * 用户头像URL
     */
    private String userAvatar;
    /**
     * 用户简介
     */
    private String userProfile;
    /**
     *
     */
    private String userRole;

    @Serial
    private static final long serialVersionUID = 1L;
}
