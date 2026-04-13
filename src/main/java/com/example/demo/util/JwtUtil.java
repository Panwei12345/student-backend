package com.example.demo.util;

import java.security.Key;
import java.util.Date;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

public class JwtUtil {

    // 🔑 密钥
    private static final String SECRET = "my-secret-key-my-secret-key-my-secret-key";
    private static final Key key = Keys.hmacShaKeyFor(SECRET.getBytes());

    // ⏰ 过期时间
    private static final long ACCESS_EXPIRATION = 1000 * 60 * 15;     // 15分钟
    private static final long REFRESH_EXPIRATION = 1000 * 60 * 60 * 24; // 24小时

    /**
     * ✅ 生成 AccessToken（短期）
     */
    public static String generateAccessToken(String username) {
        return Jwts.builder()
                .setSubject(username)
                .claim("type", "access")
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + ACCESS_EXPIRATION))
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }

    /**
     * ✅ 生成 RefreshToken（长期）
     */
    public static String generateRefreshToken(String username) {
        return Jwts.builder()
                .setSubject(username)
                .claim("type", "refresh")
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + REFRESH_EXPIRATION))
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }

    /**
     * ✅ 解析 Token
     */
    public static Claims parseToken(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    /**
     * ✅ 获取用户名
     */
    public static String getUsername(String token) {
        return parseToken(token).getSubject();
    }

    /**
     * ✅ 判断是否过期
     */
    public static boolean isExpired(String token) {
        try {
            return parseToken(token).getExpiration().before(new Date());
        } catch (Exception e) {
            return true;
        }
    }

    /**
     * ✅ 判断是不是 AccessToken
     */
    public static boolean isAccessToken(String token) {
        return "access".equals(parseToken(token).get("type"));
    }

    /**
     * ✅ 判断是不是 RefreshToken
     */
    public static boolean isRefreshToken(String token) {
        return "refresh".equals(parseToken(token).get("type"));
    }
}