package com.itxinfei.taxi.common.util;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Date;

/**
 * @author itxinfei
 */
public class JwtUtil {

    private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(JwtUtil.class);

    /**
     * 密钥，仅服务端存储
     */
    private static final String SECRET = "ko346134h_we]rg3in_yip1!";

    /**
     * 由原始密钥派生 64 字节签名密钥（HS512 要求密钥长度不小于 512 位）
     */
    private static final SecretKey KEY = Keys.hmacShaKeyFor(deriveKey());

    private static byte[] deriveKey() {
        try {
            return MessageDigest.getInstance("SHA-512").digest(SECRET.getBytes(StandardCharsets.UTF_8));
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("SHA-512 不可用", e);
        }
    }

    /**
     * 生成令牌
     *
     * @param subject   主题
     * @param issueDate 签发时间
     * @return 令牌
     */
    public static String createToken(String subject, Date issueDate) {
        return Jwts.builder()
                .subject(subject)
                .issuedAt(issueDate)
                .expiration(new Date(System.currentTimeMillis() + 1000L * 60 * 60 * 24 * 30))
                .signWith(KEY)
                .compact();
    }

    /**
     * 解密 jwt
     *
     * @param token 令牌
     * @return 主题
     */
    public static String parseToken(String token) {
        try {
            Claims claims = Jwts.parser()
                    .verifyWith(KEY)
                    .build()
                    .parseSignedClaims(token)
                    .getPayload();
            if (claims != null) {
                return claims.getSubject();
            }
        } catch (ExpiredJwtException e) {
            log.info("jwt过期了");
        }
        return "";
    }
}