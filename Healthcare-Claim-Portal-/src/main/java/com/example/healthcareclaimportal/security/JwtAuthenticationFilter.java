package com.example.healthcareclaimportal.security;

import com.example.healthcareclaimportal.constant.ExceptionConstant;
import com.example.healthcareclaimportal.constant.LogConstant;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.*;
import java.util.Collection;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Slf4j
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtTokenProvider jwtTokenProvider;
    private final JwtBlacklistService jwtBlacklistService;

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        String header = request.getHeader("Authorization");

        if (StringUtils.hasText(header) && header.startsWith("Bearer ")) {
            String token = header.substring(7);


            if (jwtBlacklistService.isTokenBlacklisted(token)) {
                log.warn("Rejected blacklisted token: {}", token);
                log.warn(LogConstant.BLACKLISTED_TOKEN_REJECTED, token);
                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                response.getWriter().write("Token is blacklisted. Please login again.");
                response.getWriter().write(ExceptionConstant.TOKEN_BLACKLISTED);
                return;
            }

            if (jwtTokenProvider.validateToken(token)) {
                String subject = jwtTokenProvider.getSubject(token);

                var claims = Jwts.parserBuilder()
                        .setSigningKey(Keys.hmacShaKeyFor(jwtTokenProviderKeyBytes()))
                        .build()
                        .parseClaimsJws(token)
                        .getBody();

                var rolesObj = claims.get("roles");
                Collection<SimpleGrantedAuthority> authorities = List.of();

                if (rolesObj instanceof java.util.Collection) {
                    authorities = ((java.util.Collection<?>) rolesObj).stream()
                            .map(Object::toString)
                            .map(SimpleGrantedAuthority::new)
                            .collect(Collectors.toList());
                }

                UsernamePasswordAuthenticationToken auth =
                        new UsernamePasswordAuthenticationToken(subject, null, authorities);
                SecurityContextHolder.getContext().setAuthentication(auth);
            }
        }

        filterChain.doFilter(request, response);
    }

    private byte[] jwtTokenProviderKeyBytes() {
        try {
            java.lang.reflect.Field keyField = jwtTokenProvider.getClass().getDeclaredField("key");
            keyField.setAccessible(true);
            Object key = keyField.get(jwtTokenProvider);
            java.lang.reflect.Method m = key.getClass().getMethod("getEncoded");
            return (byte[]) m.invoke(key);
        } catch (Exception e) {
            log.error("Unable to extract key bytes", e);
            log.error(LogConstant.TOKEN_KEY_EXTRACTION_ERROR, e);
            return new byte[0];
        }
    }
}
