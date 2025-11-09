package com.ecom.customer_order.config;

import java.io.IOException;
import com.ecom.customer_order.service.CustomerUserDetailsService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    @Autowired
    JwtUtils jwtUtils; // Utility class for handling JWT operations

    @Autowired
    CustomerUserDetailsService customUserDetailsService; // Service to load user details from the database

    /**
     * This method intercepts incoming HTTP requests and checks if they contain a valid JWT token.
     * If a valid token is found, it sets the authentication context.
     */
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        // Step 1: Retrieve the Authorization header from the request
        String authHeader = request.getHeader("Authorization");

        // Step 2: Check if the Authorization header is present and starts with "Bearer "
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response); // Continue with the filter chain if token is missing
            return;
        }

        // Step 3: Extract the JWT token from the header (after "Bearer ")
        String token = authHeader.substring(7);

        try {
            // Step 4: Retrieve the username from the token
            String username = jwtUtils.getUsernameFromToken(token);

            // Step 5: If username is valid and authentication is not already set, process authentication
            if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {

                // Step 6: Load user details from the database
                UserDetails userDetails = customUserDetailsService.loadUserByUsername(username);

                // Step 7: Validate the token against user details
                if (jwtUtils.validateToken(token, userDetails)) {

                    // Step 8: Create authentication token with user details and granted authorities
                    UsernamePasswordAuthenticationToken authenticationToken =
                            new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());

                    // Step 9: Set additional details for authentication
                    authenticationToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

                    // Step 10: Set authentication in the security context
                    SecurityContextHolder.getContext().setAuthentication(authenticationToken);
                }
            }
        } catch (Exception e) {
            // Handle token parsing or validation errors (empty catch block can be improved for logging)
        }

        // Step 11: Continue with the filter chain
        filterChain.doFilter(request, response);
    }

}
