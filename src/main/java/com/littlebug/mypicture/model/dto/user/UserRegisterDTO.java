package com.littlebug.mypicture.model.dto.user;


import lombok.Data;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * UserRegister面向普通用户自主注册账号（如网站的 “注册” 功能），是用户主动创建自己账号的入口。未登录的匿名用户或新用户，通过提交账号、密码等信息完成注册，成为系统的普通用户。
 */
@Data
public class UserRegisterDTO {
    private static final long serialVersionUID = 8735650154179439661L;
    /**
     * 账号
     */
    private String userAccount;
    /**
     * 密码
     */
    private String userPassword;
    /**
     * 确认密码
     */
    private String checkPassword;

    /**
     * 强密码：至少6位，包括至少1个大写字母，1个小写字母，1个数字，1个特殊字符
     * @return  匹配值
     */
    public boolean checkUserPassword() {

        String passwordRegex = "^.*(?=.{6,})(?=.*\\d)(?=.*[A-Z])(?=.*[a-z])(?=.*[!@\\.#$%^&*? ]).*$";
        return this.userPassword.matches(passwordRegex);
    }

    /**
     *
     * @return  匹配值
     */
    public boolean checkUserAccount() {
        String accountRegex = "^[a-zA-Z0-9_-]{4,20}$";
        return this.userAccount.matches(accountRegex);
    }
    public boolean isPasswordEqual() {return this.userPassword.equals(this.checkPassword);}
}
