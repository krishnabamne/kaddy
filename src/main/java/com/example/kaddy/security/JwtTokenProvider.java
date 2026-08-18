package com.example.kaddy.security;

import com.example.kaddy.exception.AccountCreationException;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.UnsupportedJwtException;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.security.Key;
import java.util.Date;

@Component
public class JwtTokenProvider {

    @Value("${app.jwt-secret}")
    private String jwtSecret;

    @Value("${app-jwt-expiration-milliseconds}")
    private long jwtExpirationDate;

    //generate JWT token
    public String generateToken(Authentication authentication){

        String username = authentication.getName();

        Date currentDate = new Date();

        Date expiredate = new Date(currentDate.getTime() + jwtExpirationDate);

        String token = Jwts.builder()
                .subject(username)
                .issuedAt(currentDate)
                .expiration(expiredate)
                .signWith(key()) //sign the token with the secret key and I created a method key() below first then I called it here
                .compact();

        return token;
    }

    private Key key(){
        return Keys.hmacShaKeyFor(Decoders.BASE64.decode(jwtSecret)); //decode the secret key
    }

    //get username from the JWT token
    public String getUsername(String token){
      return   Jwts.parser()
                .verifyWith((SecretKey) key()) // verify the token with the secret key
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getSubject();
    }

    //validate JWT token
    public boolean validateToken(String token){

        try {
            Jwts.parser()
                    .verifyWith((SecretKey) key())
                    .build()
                    .parse(token);
            return true;
        }catch (MalformedJwtException ex){
            throw new AccountCreationException(  HttpStatus.BAD_REQUEST + "Invalid JWT token: " + ex.getMessage());
        }catch (ExpiredJwtException ex){
            throw new AccountCreationException(  HttpStatus.BAD_REQUEST + "Expired JWT token: " + ex.getMessage());
        }catch (UnsupportedJwtException ex){
            throw new AccountCreationException(  HttpStatus.BAD_REQUEST + "Unsupported JWT token: " + ex.getMessage());
        }catch (IllegalArgumentException ex){
            throw new AccountCreationException( HttpStatus.BAD_REQUEST + "JWT claims string is empty: " + ex.getMessage());
        }
    }
}
