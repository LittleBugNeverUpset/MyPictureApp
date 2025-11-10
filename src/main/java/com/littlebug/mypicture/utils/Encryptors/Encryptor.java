package com.littlebug.mypicture.utils.Encryptors;

public interface Encryptor {
    /**
     * 加密方法
     */
    String encrypt(String plainText) ;
    
    /**
     * 验证明文与密文是否匹配
     */
    boolean verify(String plainText, String encryptedText);
    
    /**
     * 获取加密算法名称
     */
    String getAlgorithm();
}