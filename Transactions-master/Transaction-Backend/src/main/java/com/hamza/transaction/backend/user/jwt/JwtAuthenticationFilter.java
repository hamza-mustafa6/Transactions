package com.hamza.transaction.backend.user.jwt;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

/**
 * A filter that runs once per request and checks for a JWT in the Authorization header.
 * If valid, it sets the authentication in the SecurityContext.
 */
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtUtil jwtUtil;

    public JwtAuthenticationFilter(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain
    ) throws ServletException, IOException {

        // 1. Get Authorization header
        String header = request.getHeader("Authorization");

        if (StringUtils.hasText(header) && header.startsWith("Bearer ")) {
            String token = header.substring(7);

            try {
                // 2. Validate (will throw if expired/invalid)
                var jws = jwtUtil.parse(token);

                // 3. Extract subject + roles
                String username = jws.getPayload().getSubject();

                @SuppressWarnings("unchecked")
                List<String> roles = (List<String>) jws.getPayload().get("roles");

                List<SimpleGrantedAuthority> authorities = roles == null ? List.of() :
                        roles.stream().map(SimpleGrantedAuthority::new).collect(Collectors.toList());

                // 4. Build Authentication object
                var auth = new UsernamePasswordAuthenticationToken(username, null, authorities);

                // 5. Set it into the SecurityContext
                SecurityContextHolder.getContext().setAuthentication(auth);

            } catch (Exception ex) {
                // Token invalid or expired -> clear context
                SecurityContextHolder.clearContext();
            }
        }

        // 6. Continue down the filter chain
        filterChain.doFilter(request, response);
    }

}