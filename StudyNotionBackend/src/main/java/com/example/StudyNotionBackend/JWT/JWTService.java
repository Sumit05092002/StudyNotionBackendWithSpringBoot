package com.example.StudyNotionBackend.JWT;

import com.example.StudyNotionBackend.Models.Users;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.apache.commons.codec.digest.HmacAlgorithms;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Service
public class JWTService {

    private final static String SecretKey="alQ4d0xxM2ZWelg5blI2cFllS2IwQ2dVTXNIZDJBaVE=";

    public String extractEmail(String token) {
        return Jwts
                .parserBuilder()
                .setSigningKey(getSignKey())
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }


    public boolean isTokenValid(String token, String email, Users user) {
        if(tokenNotExpired(token)){
            if(email.equals(user.getEmail())){
                return true;
            }else{
                return false;
            }
        }else{
            return false;
        }
    }

    private boolean tokenNotExpired(String token) {
        Date expirationTime = Jwts.parserBuilder().setSigningKey(getSignKey()).build().parseClaimsJws(token).getBody().getExpiration();
        return expirationTime.after(new Date());
    }

    public String generateToken(Users user) {
        Map<String , Object> claims = new HashMap<>();
        claims.put("Role",user.getAccountType().name());
        return createToken(claims,user.getEmail());
    }

    public String createToken(Map<String,Object> claims , String subject){
        return Jwts
                .builder()
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis()+1000*60*60*10))
                .signWith(getSignKey(), SignatureAlgorithm.HS256)
                .setSubject(subject)
                .setClaims(claims)
                .compact();
    }

    public SecretKey getSignKey(){
        byte[] keyByte = Decoders.BASE64.decode(SecretKey);
        return Keys.hmacShaKeyFor(keyByte);
    }


}
