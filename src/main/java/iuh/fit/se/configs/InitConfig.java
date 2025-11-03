package iuh.fit.se.configs;

import iuh.fit.se.entities.User;
import iuh.fit.se.enums.Role;
import iuh.fit.se.repositories.UserRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Set;

@Slf4j
@Configuration
public class InitConfig {
    @Bean
    ApplicationRunner runner(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            if (userRepository.count() == 0) {
                User user = User.builder()
                        .userID("vaicamuahe")
                        .fullName("Bùi Quang Minh")
                        .email("gg@gmail.com")
                        .password(passwordEncoder.encode("123"))
                        .phoneNumber("0987654321")
//                        .roles(Set.of(Role.ADMIN.name()))
                        .build();
                userRepository.save(user);
                log.warn("admin user has been created with default password: " + user.getPassword() + " please change password");
            }
        };
    }
}
