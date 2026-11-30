package com.smash.hit.exception;

import java.io.IOException;
import java.net.URI;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.http.ProblemDetail;
import org.springframework.http.MediaType;
import org.springframework.http.converter.json.JacksonJsonHttpMessageConverter;
import org.springframework.http.server.ServletServerHttpResponse;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.oauth2.server.resource.web.BearerTokenAuthenticationEntryPoint;
import org.springframework.security.oauth2.server.resource.web.access.BearerTokenAccessDeniedHandler;
import org.springframework.stereotype.Component;

@Component
public class SecurityExceptionHandler {

    private final JacksonJsonHttpMessageConverter converter =
            new JacksonJsonHttpMessageConverter();

    public void handleUnauthorized(
            HttpServletRequest request,
            HttpServletResponse response,
            AuthenticationException ex) throws IOException {

        new BearerTokenAuthenticationEntryPoint()
                .commence(request, response, ex);

        writeResponse(request, response,
                "Authentication required or invalid access token");
    }

    public void handleForbidden(
            HttpServletRequest request,
            HttpServletResponse response,
            AccessDeniedException ex) throws IOException {

        new BearerTokenAccessDeniedHandler()
                .handle(request, response, ex);

        writeResponse(request, response, "Access denied");
    }

    private void writeResponse(
            HttpServletRequest request,
            HttpServletResponse response,
            String message) throws IOException {

        ProblemDetail problem =
                ProblemDetail.forStatus(response.getStatus());

        problem.setDetail(message);
        problem.setInstance(URI.create(request.getRequestURI()));

        converter.write(problem,
                MediaType.APPLICATION_PROBLEM_JSON,
                new ServletServerHttpResponse(response));
    }
}