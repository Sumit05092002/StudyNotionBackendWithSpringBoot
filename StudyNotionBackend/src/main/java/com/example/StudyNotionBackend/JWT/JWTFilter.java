package com.example.StudyNotionBackend.JWT;

import com.example.StudyNotionBackend.Models.CustomUserDetails;
import com.example.StudyNotionBackend.Models.Users;
import com.example.StudyNotionBackend.Service.CustomUserDetailsService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JWTFilter extends OncePerRequestFilter {
    @Autowired
    JWTService jService;
    @Autowired
    CustomUserDetailsService userDetailsService;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        //Extract the servlet path and check whether the path is login signup or verify-otp
        String path = request.getServletPath();
        if(path.equals("/signup")||path.equals("/login")||path.equals("/verify-otp")){
            filterChain.doFilter(request,response);
            return;
        }
        //Extracting the header
        final String header = request.getHeader("Authorization");
        //checking if header exists or not
        if(header == null || header.startsWith("Bearer")==false){
            filterChain.doFilter(request,response);
            return;
        }
        //Extracting the token
        final String token = header.substring(7);
        //fetching the email from the token
        String email = jService.extractEmail(token);
        if(email != null && SecurityContextHolder.getContext().getAuthentication() == null){
            //Loading the userdetails from the database
            CustomUserDetails customUserDetails = (CustomUserDetails) userDetailsService.loadUserByUsername(email);
            Users user = customUserDetails.getUser();
            //validating the token before creating authentication object and setting into Security Context Holder
            if(jService.isTokenValid(token,email,user)){
                UsernamePasswordAuthenticationToken authtoken = new UsernamePasswordAuthenticationToken(customUserDetails,null,customUserDetails.getAuthorities());
                authtoken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                SecurityContextHolder.getContext().setAuthentication(authtoken);
            }
        }
        filterChain.doFilter(request,response);
    }
}