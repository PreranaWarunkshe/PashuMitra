package com.pashumitra.security;

import com.pashumitra.service.AdminUserDetailsService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.lang.NonNull;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtService jwtService;

    // Existing Farmer/Doctor service
    private final CustomUserDetailsService customUserDetailsService;

    // New Admin service
    private final AdminUserDetailsService adminUserDetailsService;


    @Override
    protected void doFilterInternal(
            @NonNull HttpServletRequest request,
            @NonNull HttpServletResponse response,
            @NonNull FilterChain filterChain
    ) throws ServletException, IOException {

        final String authHeader = request.getHeader("Authorization");

        // Authorization header nahi hai
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }

        // JWT token nikalo
        final String jwt = authHeader.substring(7);

        try {

            // JWT se username/email extract karo
            final String username = jwtService.extractUsername(jwt);

            if (username != null &&
                    SecurityContextHolder.getContext().getAuthentication() == null) {

                UserDetails userDetails;

                // =====================================================
                // ADMIN REQUEST
                // =====================================================

                if (request.getRequestURI().startsWith("/api/admin/")) {

                    userDetails =
                            adminUserDetailsService
                                    .loadUserByUsername(username);

                }

                // =====================================================
                // FARMER / DOCTOR REQUEST
                // =====================================================

                else {

                    userDetails =
                            customUserDetailsService
                                    .loadUserByUsername(username);
                }


                // =====================================================
                // VALIDATE JWT
                // =====================================================

                if (jwtService.isTokenValid(jwt, userDetails)) {

                    UsernamePasswordAuthenticationToken authToken =
                            new UsernamePasswordAuthenticationToken(
                                    userDetails,
                                    null,
                                    userDetails.getAuthorities()
                            );

                    authToken.setDetails(
                            new WebAuthenticationDetailsSource()
                                    .buildDetails(request)
                    );

                    SecurityContextHolder.getContext()
                            .setAuthentication(authToken);
                }
            }

        } catch (Exception e) {

            // Invalid / expired token ke case mein
            // request ko unauthenticated rehne do.
            SecurityContextHolder.clearContext();
        }

        filterChain.doFilter(request, response);
    }
}