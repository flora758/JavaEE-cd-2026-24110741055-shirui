package com.util;

import java.security.MessageDigest;

/**
 * MD5 加密工具（课程作业级密码加密，与 MySQL 的 MD5() 结果一致）
 */
public final class MD5Util {

    private static final char[] HEX = "0123456789abcdef".toCharArray();

    private MD5Util() {
    }

    public static String md5(String src) {
        if (src == null) {
            return null;
        }
        try {
            byte[] bytes = MessageDigest.getInstance("MD5").digest(src.getBytes("UTF-8"));
            StringBuilder sb = new StringBuilder(bytes.length * 2);
            for (byte b : bytes) {
                sb.append(HEX[(b >> 4) & 0x0F]).append(HEX[b & 0x0F]);
            }
            return sb.toString();
        } catch (Exception e) {
            throw new RuntimeException("MD5 加密失败", e);
        }
    }
}
