package vn.vtluan.test_spam_warehouse.services;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Service
public class LiveKitTokenService {

    @Value("${livekit.api-key}")
    private String apiKey;

    @Value("${livekit.api-secret}")
    private String apiSecret;

    public String createToken(String roomName, String identity) {

        long now = System.currentTimeMillis();
        long exp = now + 3600_000;

        Map<String, Object> videoGrant = new HashMap<>();
        videoGrant.put("roomJoin", true);
        videoGrant.put("room", roomName);
        videoGrant.put("canPublish", true);
        videoGrant.put("canSubscribe", true);

        SecretKey key = Keys.hmacShaKeyFor(
                apiSecret.getBytes(StandardCharsets.UTF_8)
        );

        return Jwts.builder()
                .setIssuer(apiKey)          // iss
                .setSubject(identity)       // sub
                .setIssuedAt(new Date(now))
                .setExpiration(new Date(exp))
                .claim("video", videoGrant) // 🔥 QUAN TRỌNG
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }
}
