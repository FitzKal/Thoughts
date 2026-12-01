package com.idk.hobby.services;

import com.idk.hobby.exceptions.TokenNotFoundException;
import com.idk.hobby.models.JWTBlackListedTokens;
import com.idk.hobby.models.User;
import com.idk.hobby.repositories.BlackListRepository;
import com.idk.hobby.repositories.UserRepository;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import java.security.NoSuchAlgorithmException;
import java.util.*;
import java.util.function.Function;

@Service
public class JWTService {
    private final String secretKey;
    @Autowired
    private BlackListRepository blackListRepository;
    @Autowired
    private UserRepository userRepository;

    public JWTService() {
        try{
            KeyGenerator keyGenerator = KeyGenerator.getInstance("HmacSHA256");
            SecretKey key = keyGenerator.generateKey();
            secretKey = Base64.getEncoder().encodeToString(key.getEncoded());
        }catch (NoSuchAlgorithmException e){
            throw new RuntimeException();
        }
    }

    public String generateToken(String userName){
        Map<String, Object> claims = new HashMap<>();

        return Jwts.builder()
                .claims()
                .subject(userName)
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(new Date(System.currentTimeMillis()  + 100000 * 60 * 30))
                .and()
                .signWith(getKey())
                .compact();
    }
    private SecretKey getKey() {
        byte[] keyBytes = Decoders.BASE64.decode(secretKey);
        return Keys.hmacShaKeyFor(keyBytes);
    }

    public String extractUserNameFromToken(String token){
        return extractClaim(token,Claims::getSubject);
    }

    public String extractTokenFromRequest (HttpServletRequest request){
        var header = request.getHeader("Authorization");
        if (header != null && header.startsWith("Bearer")){
            return header.substring(7);
        }
        else{
            throw new TokenNotFoundException("Token not found in request");
        }

    }

    private Claims extractAllClaims(String token){
        return Jwts.parser()
                .verifyWith(getKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    private  <T> T extractClaim(String token, Function<Claims,T> claimsResolver){
        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }

    private Date extractExpirationDate(String token){
        return (extractClaim(token,Claims::getExpiration));
    }

    private boolean isTokenExpired(String token){
        return extractExpirationDate(token).before(new Date());
    }

    public boolean validateToken(String token, UserDetails userDetails){
        final String username = extractUserNameFromToken(token);
        return (username.equals(userDetails.getUsername()) && !isTokenExpired(token));
    }

    public void addToBlackList(HttpServletRequest request){
        String token = extractTokenFromRequest(request);
        blackListRepository.save(JWTBlackListedTokens.builder().token(token)
                .expirationDate(extractExpirationDate(token)).build());
    }

    public List<JWTBlackListedTokens> getBlackList(){
        return blackListRepository.findAll();
    }

    public boolean checkIfTokenIsBlackListed(String token){
        return blackListRepository.existsById(token);
    }

    public User getUserFromRequest(HttpServletRequest request) {
        var tokenFromRequest = extractTokenFromRequest(request);
        var username = extractUserNameFromToken(tokenFromRequest);
        return userRepository.findByUserName(username);
    }
}
