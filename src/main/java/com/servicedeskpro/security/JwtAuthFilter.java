package com.servicedeskpro.security;
import jakarta.servlet.*; import jakarta.servlet.http.*; import org.springframework.security.authentication.UsernamePasswordAuthenticationToken; import org.springframework.security.core.context.SecurityContextHolder; import org.springframework.security.core.userdetails.UserDetails; import org.springframework.security.web.authentication.WebAuthenticationDetailsSource; import org.springframework.stereotype.Component; import org.springframework.web.filter.OncePerRequestFilter; import java.io.IOException;
@Component public class JwtAuthFilter extends OncePerRequestFilter {
 private final JwtService jwt; private final CustomUserDetailsService users; public JwtAuthFilter(JwtService j,CustomUserDetailsService u){jwt=j;users=u;}
 protected void doFilterInternal(HttpServletRequest req,HttpServletResponse res,FilterChain chain)throws ServletException,IOException{
 String h=req.getHeader("Authorization"); if(h!=null&&h.startsWith("Bearer ")){try{String token=h.substring(7),email=jwt.email(token);if(SecurityContextHolder.getContext().getAuthentication()==null){UserDetails d=users.loadUserByUsername(email);if(jwt.valid(token,d.getUsername())){var a=new UsernamePasswordAuthenticationToken(d,null,d.getAuthorities());a.setDetails(new WebAuthenticationDetailsSource().buildDetails(req));SecurityContextHolder.getContext().setAuthentication(a);}}}catch(RuntimeException e){SecurityContextHolder.clearContext();}} chain.doFilter(req,res);
 }
}
