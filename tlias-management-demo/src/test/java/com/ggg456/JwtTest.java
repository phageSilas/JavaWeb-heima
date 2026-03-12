package com.ggg456;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.junit.jupiter.api.Test;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class JwtTest {

    @Test
    public void jwtTest() {
        Map<String, Object> map = new HashMap<>();
        map.put("id", 1);

        String jwt=Jwts.builder()//创建jwt
                .signWith(SignatureAlgorithm.HS256, "aXRoZWltYQ==")//指定签名算法,其中signWith的String默认为Base64编码
                .addClaims(map)//添加自定义数据
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 3600 * 2))//设置过期时间

                .compact();//创建jwt

        System.out.println(jwt);

    }

    @Test
    public void parseJwt() {
        String jwt="eyJhbGciOiJIUzI1NiJ9.eyJpZCI6MSwiZXhwIjoxNzcyOTAzMzE1fQ.i68k9OXvAk-pvJPRfcTl_XGfZsKcUzzyScMvffQCLgI";

        Claims claims = Jwts.parser()//解析jwt
                .setSigningKey("aXRoZWltYQ==")//指定加密算法
                .parseClaimsJws(jwt)//解析jwt
                .getBody();//获取jwt中的数据,返回Claims

        System.out.println(claims);



    }
}
