package com.littlebug.mypicture.model.dto.user;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;


/**
 * 用户登录请求
 *
 * Serializable：实现 Java 内置的Serializable接口（标记接口），表示该类的对象可以被序列化（如通过网络传输、存储到缓存等）。在分布式系统或需要会话持久化的场景中，这个接口是必要的。
 */
@Data
public class UserLoginDTO implements Serializable{
    @Serial
    private static final long serialVersionUID = 8735650154179439661L;
    private String userAccount;
    private String userPassword;

}
