package com.rch.ecommerce.utilities;


import com.nimbusds.jose.*;
import com.nimbusds.jose.crypto.RSASSASigner;
import com.nimbusds.jose.crypto.RSASSAVerifier;
import com.nimbusds.jwt.JWTClaimsSet;
import com.nimbusds.jwt.SignedJWT;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.core.io.Resource;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;
import java.util.Date;

@Component
public class JwtUtility {
    @Value("classpath:jwtKeys/private_key.pem")
    private Resource privateKeyString;

    @Value("classpath:jwtKeys/public_key.pem")
    private Resource publicKeyString;

    private PrivateKey privateKey;
    private PublicKey publicKey;


    private static final long ACCESS_TOKEN_EXPIRATION = 3 * 60 * 1000;
    private static final long REFRESH_TOKEN_EXPIRATION = 24 * 60 * 60 * 1000;

    @PostConstruct
    public void init() {
        try {
            this.privateKey = loadPrivateKey(privateKeyString);
            this.publicKey = loadPublicKey(publicKeyString);
        } catch (IOException | NoSuchAlgorithmException | InvalidKeySpecException e) {
            throw new RuntimeException("Error al cargar las claves JWT (private/public).", e);
        }
    }



    public String generateAccessToken(Long userId) throws Exception {
        return generateJWT(userId, ACCESS_TOKEN_EXPIRATION);
    }

    public String generateRefreshToken(Long userId) throws Exception {
        return generateJWT(userId, REFRESH_TOKEN_EXPIRATION);
    }





    public String generateJWT(Long userId,long expirationTime) throws Exception {
        JWSSigner signer = new RSASSASigner(this.privateKey);

        Date now = new Date();
        JWTClaimsSet claimsSet = new JWTClaimsSet.Builder()
                .subject(userId.toString())
                .issueTime(now)
                .expirationTime(new Date(now.getTime() + expirationTime))
                .build();

        SignedJWT signedJWT = new SignedJWT(new JWSHeader(JWSAlgorithm.RS256), claimsSet);
        signedJWT.sign(signer);

        return signedJWT.serialize();
    }





    public JWTClaimsSet parseJWT(String jwt) throws Exception {
        SignedJWT signedJWT = SignedJWT.parse(jwt);

        JWSVerifier verifier = new RSASSAVerifier((RSAPublicKey) this.publicKey);

        if (!signedJWT.verify(verifier)) {
            throw new JOSEException("Invalid signature");
        }

        JWTClaimsSet claimsSet = signedJWT.getJWTClaimsSet();
        if (claimsSet.getExpirationTime().before(new Date())) {
            throw new JOSEException("Expired token");
        }
        return claimsSet;
    }


    public Long getUserIdFromJWT(String jwt) throws Exception {
        JWTClaimsSet claims = parseJWT(jwt);
        return Long.parseLong(claims.getSubject());
    }
    public boolean validateToken(String token, UserDetails userDetails) {
        try {
            Long userId = getUserIdFromJWT(token);
            return userId.equals(Long.parseLong(userDetails.getUsername()));
        } catch (Exception e) {
            return false;
        }
    }



    private PrivateKey loadPrivateKey(Resource resource) throws IOException, InvalidKeySpecException, NoSuchAlgorithmException {
        byte[] keyBytes = Files.readAllBytes(Paths.get(resource.getURI()));
        String privateKeyPEM = new String(keyBytes, StandardCharsets.UTF_8)
                .replace("-----BEGIN PRIVATE KEY-----", "")
                .replace("-----END PRIVATE KEY-----", "")
                .replaceAll("\\s", "");

        byte[] decodedKey = Base64.getDecoder().decode(privateKeyPEM);

        KeyFactory keyFactory = KeyFactory.getInstance("RSA");
        return keyFactory.generatePrivate(new PKCS8EncodedKeySpec(decodedKey));
    }

    private PublicKey loadPublicKey(Resource resource) throws IOException, NoSuchAlgorithmException, InvalidKeySpecException {
        byte[] keyBytes = Files.readAllBytes(Paths.get(resource.getURI()));
        String publicKeyPEM = new String(keyBytes, StandardCharsets.UTF_8)
                .replace("-----BEGIN PUBLIC KEY-----", "")
                .replace("-----END PUBLIC KEY-----", "")
                .replaceAll("\\s", "");

        byte[] decodedKey = Base64.getDecoder().decode(publicKeyPEM);

        KeyFactory keyFactory = KeyFactory.getInstance("RSA");
        return keyFactory.generatePublic(new X509EncodedKeySpec(decodedKey));
    }

    private boolean isTokenExpired(String token) {
        try {
            JWTClaimsSet claims = parseJWT(token);
            return claims.getExpirationTime().before(new Date());
        } catch (Exception e) {
            return true;
        }
    }






}
