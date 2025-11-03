package iuh.fit.se.services;

import com.nimbusds.jose.JOSEException;
import iuh.fit.se.dto.request.AuthenticationRequest;
import iuh.fit.se.dto.request.IntrospectRequest;
import iuh.fit.se.dto.respone.AuthenticationRespone;
import iuh.fit.se.dto.respone.IntrospectRespone;

import java.text.ParseException;

public interface AuthenticationService {
    AuthenticationRespone authenticate(AuthenticationRequest request);
    IntrospectRespone introspect(IntrospectRequest request) throws JOSEException, ParseException;
    boolean isValidated(String token) throws ParseException, JOSEException;
}
