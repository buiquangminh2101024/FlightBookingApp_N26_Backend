package iuh.fit.se.services.impl;

import com.nimbusds.jose.*;
import com.nimbusds.jose.crypto.MACSigner;
import com.nimbusds.jose.crypto.MACVerifier;
import com.nimbusds.jwt.JWTClaimsSet;
import com.nimbusds.jwt.JWTParser;
import com.nimbusds.jwt.SignedJWT;
import iuh.fit.se.dto.request.AuthenticationRequest;
import iuh.fit.se.dto.request.IntrospectRequest;
import iuh.fit.se.dto.respone.AuthenticationRespone;
import iuh.fit.se.dto.respone.IntrospectRespone;
import iuh.fit.se.entities.User;
import iuh.fit.se.exception.AppException;
import iuh.fit.se.exception.ErrorCode;
import iuh.fit.se.repositories.UserRepository;
import iuh.fit.se.services.AuthenticationService;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.experimental.NonFinal;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.text.ParseException;
import java.time.*;
import java.util.Date;

@Slf4j
@Service
@RequiredArgsConstructor
@FieldDefaults(makeFinal = true)
public class AuthenticationServiceImpl implements AuthenticationService {
    private UserRepository userRepository;
    @Value("${jwt.signer_key}")
    @NonFinal
    private String signerKey;
    @Value("${jwt.duration}")
    @NonFinal
    private int duration;

    @Override
    public AuthenticationRespone authenticate(AuthenticationRequest request) {
        User user = userRepository.findByIdRaw(request.getUserID());

        PasswordEncoder passwordEncoder = new BCryptPasswordEncoder(10);
        boolean authenticated = passwordEncoder.matches(request.getPassword(), user.getPassword());

        if (!authenticated)
            throw  new AppException(ErrorCode.UNAUTHENTICATED);

        String token = generateToken(user);

        return new AuthenticationRespone(token, true);
    }

    private String generateToken(User user) {
        // Cho biết thuật toán để tạo token
        JWSHeader header = new JWSHeader(JWSAlgorithm.HS512);

        // Cho biết nội dung(subject) là gì, ai là người phát(issuer),....
        JWTClaimsSet jwtClaimsSet = new JWTClaimsSet.Builder()
                .subject(user.getUserID())
                .issuer("FromBuiQuangMinh")
                .issueTime(new Date())
                .expirationTime(Date.from(
                        Instant.now().plus(Duration.ofSeconds(duration))
                ))
//                .claim("scope", buildScope(user))
                .build();

        Payload payload = new Payload(jwtClaimsSet.toJSONObject());

        JWSObject jwsObject = new JWSObject(header, payload);

        try {
            jwsObject.sign(new MACSigner(signerKey));
            return jwsObject.serialize();
        } catch (JOSEException e) {
            log.error("Không thể tạo token: {}", e.getMessage());
            throw new RuntimeException(e);
        }
    }

    @Override
    public IntrospectRespone introspect(IntrospectRequest request) throws JOSEException, ParseException {
        String token = request.getToken();
        return IntrospectRespone.builder().valid(isValidated(token)).build();
    }

    @Override
    public boolean isValidated(String token) throws ParseException, JOSEException {
        JWSVerifier verifier = new MACVerifier(signerKey);

        SignedJWT signedJWT = SignedJWT.parse(token);

        Date expiration = signedJWT.getJWTClaimsSet().getExpirationTime();

        boolean verified = signedJWT.verify(verifier);

        return verified && expiration.after(new Date());
    }

//    private String buildScope(User user) {
//        StringJoiner joiner = new StringJoiner(" ");
//        if (!CollectionUtils.isEmpty(user.getRoles()))
//            user.getRoles().forEach(joiner::add);
//        return joiner.toString();
//    }
}
