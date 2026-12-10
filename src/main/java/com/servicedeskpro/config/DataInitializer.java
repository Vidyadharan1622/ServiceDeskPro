package com.servicedeskpro.config;
import com.servicedeskpro.model.*; import com.servicedeskpro.repository.UserRepository; import org.springframework.beans.factory.annotation.Value; import org.springframework.boot.CommandLineRunner; import org.springframework.context.annotation.*; import org.springframework.security.crypto.password.PasswordEncoder;
@Configuration public class DataInitializer {
 @Bean CommandLineRunner seed(UserRepository users,PasswordEncoder encoder,@Value("${app.admin.email}") String email,@Value("${app.admin.password}") String password){return args->{if(!users.existsByEmail(email.toLowerCase()))users.save(new AppUser("Service Desk Admin",email,encoder.encode(password),Role.ADMIN));};}
}
