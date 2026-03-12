package com.ggg456.utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

import java.util.Map;

public class JwtUtils {
    public static String generateToken(Map<String, Object> claims) {
        return Jwts.builder()//创建jwt
                .addClaims(claims)//添加自定义数据
                .signWith(SignatureAlgorithm.HS256, "aXRoZWltYQ==")//指定签名算法,其中signWith的String默认为Base64编码
                .compact();//创建jwt
    }
    public static Claims parseJwt(String jwt) {
        return Jwts.parser()//解析jwt
                .setSigningKey("aXRoZWltYQ==")//指定签名算法,其中signWith的String默认为Base64编码
                .parseClaimsJws(jwt)//解析jwt
                .getBody();
    }
}
