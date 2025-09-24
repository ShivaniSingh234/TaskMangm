//package com.example.taskmanager.config;
//
//import com.example.taskmanager.service.CustomUserDetailsService;
//import com.example.taskmanager.util.JwtUtils;
//import org.springframework.security.core.context.SecurityContextHolder;
//import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
//import jakarta.servlet.*;
//import jakarta.servlet.http.*;
//import org.springframework.web.filter.OncePerRequestFilter;
//import java.io.IOException;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.stereotype.Component;
//
//
//@Component
//public class JwtAuthenticationFilter extends OncePerRequestFilter {
//
//    private final JwtUtils jwtUtils;
//    private final CustomUserDetailsService userDetailsService;
//
//    public JwtAuthenticationFilter(JwtUtils jwtUtils, CustomUserDetailsService uds) {
//        this.jwtUtils = jwtUtils;
//        this.userDetailsService = uds;
//    }
//
//    @Override
//    protected void doFilterInternal(HttpServletRequest request,
//                                    HttpServletResponse response, FilterChain filterChain)
//            throws ServletException, IOException {
//
//        String header = request.getHeader("Authorization");
//        String token = null;
//        if (header != null && header.startsWith("Bearer ")) {
//            token = header.substring(7);
//        }
//
//        if (token != null && jwtUtils.validateToken(token) && SecurityContextHolder.getContext().getAuthentication() == null) {
//            String username = jwtUtils.getUsernameFromToken(token);
//            UserDetails userDetails = userDetailsService.loadUserByUsername(username);
//            var auth = new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
//            SecurityContextHolder.getContext().setAuthentication(auth);
//        }
//
//        filterChain.doFilter(request, response);
//    }
//}
