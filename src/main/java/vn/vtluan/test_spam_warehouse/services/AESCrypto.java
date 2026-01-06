package vn.vtluan.test_spam_warehouse.services;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Base64;
import java.util.Map;

import static java.security.KeyRep.Type.SECRET;

@Service
public class AESCrypto {
    private static final String SECRET = "CRM_EASYPOS";

    public Map<String, Object> decrypt(String token) throws Exception {

        // 1. base64 decode
        byte[] raw = Base64.getDecoder().decode(token);

        // 2. extract IV (16 bytes)
        byte[] iv = Arrays.copyOfRange(raw, 0, 16);

        // 3. extract cipher text
        byte[] cipherText = Arrays.copyOfRange(raw, 16, raw.length);

        // 4. SHA-256 key (32 bytes)
        MessageDigest sha256 = MessageDigest.getInstance("SHA-256");
        byte[] keyBytes = sha256.digest(SECRET.getBytes(StandardCharsets.UTF_8));

        SecretKeySpec key = new SecretKeySpec(keyBytes, "AES");

        // 5. decrypt
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(
                Cipher.DECRYPT_MODE,
                key,
                new IvParameterSpec(iv)
        );

        byte[] decrypted = cipher.doFinal(cipherText);

        String json = new String(decrypted, StandardCharsets.UTF_8);

        // 6. parse JSON
        ObjectMapper mapper = new ObjectMapper();
        return mapper.readValue(json, Map.class);
    }
}
